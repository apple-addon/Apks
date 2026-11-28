package hk;

import fk.C4978v;
import kotlin.jvm.internal.C5267k;

/* JADX INFO: renamed from: hk.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5039v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4978v f59374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f59375b;

    /* JADX INFO: renamed from: hk.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C5267k implements p308oi.p<p088dk.e, Integer, Boolean> {
        @Override // p308oi.p
        public final Boolean invoke(p088dk.e eVar, Integer num) {
            p088dk.e p8 = eVar;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(p8, "p0");
            C5039v c5039v = (C5039v) this.receiver;
            c5039v.getClass();
            boolean z10 = !p8.i(iIntValue) && p8.g(iIntValue).b();
            c5039v.f59375b = z10;
            return Boolean.valueOf(z10);
        }
    }

    public C5039v(p088dk.e descriptor) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        this.f59374a = new C4978v(descriptor, new a(2, this, C5039v.class, "readIfAbsent", "readIfAbsent(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", 0));
    }
}
