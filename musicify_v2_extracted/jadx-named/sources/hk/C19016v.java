package hk;

import dk.InterfaceC18177e;
import fk.C18579v;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: hk.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19016v {

    /* JADX INFO: renamed from: a */
    public final C18579v f60936a;

    /* JADX INFO: renamed from: b */
    public boolean f60937b;

    /* JADX INFO: renamed from: hk.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C19980k implements InterfaceC21237p<InterfaceC18177e, Integer, Boolean> {
        @Override // p803oi.InterfaceC21237p
        public final Boolean invoke(InterfaceC18177e interfaceC18177e, Integer num) {
            InterfaceC18177e p8 = interfaceC18177e;
            int iIntValue = num.intValue();
            C19981l.m26525g(p8, "p0");
            C19016v c19016v = (C19016v) this.receiver;
            c19016v.getClass();
            boolean z10 = !p8.mo24202i(iIntValue) && p8.mo24200g(iIntValue).mo24195b();
            c19016v.f60937b = z10;
            return Boolean.valueOf(z10);
        }
    }

    public C19016v(InterfaceC18177e descriptor) {
        C19981l.m26525g(descriptor, "descriptor");
        this.f60936a = new C18579v(descriptor, new a(2, this, C19016v.class, "readIfAbsent", "readIfAbsent(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", 0));
    }
}
