package p933wd;

import p674hd.InterfaceC18919A;
import p798od.InterfaceC21185c;
import p915vd.InterfaceC23740b;

/* JADX INFO: renamed from: wd.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C24681d extends C24678a {

    /* JADX INFO: renamed from: c */
    public final String f84153c;

    public C24681d(InterfaceC23740b interfaceC23740b, InterfaceC21185c interfaceC21185c, String str) {
        super(interfaceC23740b, interfaceC21185c);
        this.f84153c = str;
    }

    @Override // p933wd.AbstractC24689l, p915vd.AbstractC23742d
    /* JADX INFO: renamed from: b */
    public final String mo30092b() {
        return this.f84153c;
    }

    @Override // p933wd.C24678a, p915vd.AbstractC23742d
    /* JADX INFO: renamed from: c */
    public InterfaceC18919A.a mo30093c() {
        return InterfaceC18919A.a.PROPERTY;
    }

    @Override // p933wd.C24678a
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public C24681d mo30091a(InterfaceC21185c interfaceC21185c) {
        return this.f84167b == interfaceC21185c ? this : new C24681d(this.f84166a, interfaceC21185c, this.f84153c);
    }
}
