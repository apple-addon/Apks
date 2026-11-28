package p933wd;

import p674hd.InterfaceC18919A;
import p798od.InterfaceC21185c;
import p915vd.AbstractC23742d;
import p915vd.InterfaceC23740b;

/* JADX INFO: renamed from: wd.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24680c extends AbstractC24689l {

    /* JADX INFO: renamed from: c */
    public final String f84152c;

    public C24680c(InterfaceC23740b interfaceC23740b, InterfaceC21185c interfaceC21185c, String str) {
        super(interfaceC23740b, interfaceC21185c);
        this.f84152c = str;
    }

    @Override // p915vd.AbstractC23742d
    /* JADX INFO: renamed from: a */
    public final AbstractC23742d mo30091a(InterfaceC21185c interfaceC21185c) {
        return this.f84167b == interfaceC21185c ? this : new C24680c(this.f84166a, interfaceC21185c, this.f84152c);
    }

    @Override // p933wd.AbstractC24689l, p915vd.AbstractC23742d
    /* JADX INFO: renamed from: b */
    public final String mo30092b() {
        return this.f84152c;
    }

    @Override // p915vd.AbstractC23742d
    /* JADX INFO: renamed from: c */
    public final InterfaceC18919A.a mo30093c() {
        return InterfaceC18919A.a.EXTERNAL_PROPERTY;
    }
}
