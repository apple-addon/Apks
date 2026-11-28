package p360R3;

import p521Z3.C8209w;
import p521Z3.InterfaceC8176F;

/* JADX INFO: renamed from: R3.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4961E extends C8209w {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4962F f16707b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4961E(C4962F c4962f, InterfaceC8176F interfaceC8176F) {
        super(interfaceC8176F);
        this.f16707b = c4962f;
    }

    @Override // p521Z3.C8209w, p521Z3.InterfaceC8176F
    public final long getDurationUs() {
        return this.f16707b.f16732f0;
    }
}
