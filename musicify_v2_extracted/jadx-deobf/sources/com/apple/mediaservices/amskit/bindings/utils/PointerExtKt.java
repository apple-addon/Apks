package com.apple.mediaservices.amskit.bindings.utils;

import bi.C10083v;
import kotlin.Metadata;
import org.bytedeco.javacpp.Pointer;
import p012Ac.C0114a;
import p128Fj.C1455d;
import p128Fj.C1471t;
import p128Fj.InterfaceC1460i;
import p902ui.C23539j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\n\b\u0000\u0010\u0001*\u0004\u0018\u00010\u0000*\u00028\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m26487d2 = {"Lorg/bytedeco/javacpp/Pointer;", "T", "LFj/i;", "fromPointerVector", "(Lorg/bytedeco/javacpp/Pointer;)LFj/i;", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PointerExtKt {
    public static final <T extends Pointer> InterfaceC1460i<T> fromPointerVector(T t9) {
        return t9 == null ? C1455d.f4488a : C1471t.m2516H(C10083v.m14430Q(C23539j.m29867o(t9.limit())), new C0114a(t9, 0));
    }
}
