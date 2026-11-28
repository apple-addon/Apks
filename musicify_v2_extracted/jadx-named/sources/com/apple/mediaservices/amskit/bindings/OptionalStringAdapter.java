package com.apple.mediaservices.amskit.bindings;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Metadata;
import org.bytedeco.javacpp.annotation.Adapter;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Target({ElementType.METHOD, ElementType.PARAMETER})
@Platform(include = {"AMSKit/Android/library/src/main/cpp/OptionalStringAdapter.hpp"})
@Adapter("AMSCore::OptionalStringAdapter")
@Metadata(m26486d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0081\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/OptionalStringAdapter;", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface OptionalStringAdapter {
}
