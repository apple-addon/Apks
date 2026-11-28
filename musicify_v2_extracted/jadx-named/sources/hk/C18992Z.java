package hk;

import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p212K.C2951F;
import p569bk.InterfaceC10098j;
import p660gk.AbstractC18808c;
import p660gk.AbstractC18817l;

/* JADX INFO: renamed from: hk.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18992Z {
    /* JADX INFO: renamed from: a */
    public static final <T> AbstractC18817l m25204a(AbstractC18808c json, T t9, InterfaceC10098j<? super T> serializer) {
        C19981l.m26525g(json, "json");
        C19981l.m26525g(serializer, "serializer");
        C19964F c19964f = new C19964F();
        new C18977J(json, new C2951F(c19964f, 6)).mo24454P(serializer, t9);
        T t10 = c19964f.f64587a;
        if (t10 != null) {
            return (AbstractC18817l) t10;
        }
        C19981l.m26531m("result");
        throw null;
    }
}
