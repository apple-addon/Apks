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
@Target({ElementType.METHOD})
@Platform(include = {"AMSKit/Android/library/src/main/cpp/ExpectedEnumAdapter.hpp"})
@Adapter("AMSCore::ExpectedEnumAdapter")
@Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0081\u0002\u0018\u00002\u00020\u0001B\n\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003R\u000f\u0010\u0002\u001a\u00020\u0003¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/ExpectedEnumAdapter;", "", "value", "", "()Ljava/lang/String;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface ExpectedEnumAdapter {
    String value() default "std::uint8_t";
}
