/*
 * Copyright (c) 2022-present Charles7c Authors. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package top.continew.admin.service.controller;

import cn.dev33.satoken.annotation.SaIgnore;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import top.continew.admin.service.service.DemoService;
import top.continew.starter.web.model.R;

/**
 * 示例 API（用于验证 continew-service 业务模块是否正常装载）
 *
 * @author Charles7c
 * @since 5.0.0
 */
@SaIgnore
@Tag(name = "示例 API")
@RestController
@RequiredArgsConstructor
@RequestMapping("/demo")
public class DemoController {

    private final DemoService demoService;

    /**
     * 打招呼
     *
     * @param name 名称
     * @return 问候语
     */
    @Operation(summary = "打招呼")
    @GetMapping("/hello")
    public R<String> hello(
        @Parameter(description = "名称") @RequestParam(required = false) String name) {
        return R.ok(demoService.hello(name));
    }
}
