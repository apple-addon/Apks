package com.apple.mediaservices.amskit.bindings.utils;

import Ac.a;
import Fj.d;
import Fj.i;
import Fj.t;
import kotlin.Metadata;
import org.bytedeco.javacpp.Pointer;
import p042bi.v;
import p425ui.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\n\b\u0000\u0010\u0001*\u0004\u0018\u00010\u0000*\u00028\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lorg/bytedeco/javacpp/Pointer;", "T", "LFj/i;", "fromPointerVector", "(Lorg/bytedeco/javacpp/Pointer;)LFj/i;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PointerExtKt {
    public static final <T extends Pointer> i<T> fromPointerVector(T t9) {
        return t9 == null ? d.f4468a : t.H(v.Q(j.o(t9.limit())), new a(t9, 0));
    }
}
