package p933wd;

import p013Ad.C0128n;
import p798od.AbstractC21189g;

/* JADX INFO: renamed from: wd.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24684g extends C24683f {

    /* JADX INFO: renamed from: c */
    public final String f84154c;

    public C24684g(AbstractC21189g abstractC21189g, C0128n c0128n) {
        super(abstractC21189g, c0128n);
        String name = abstractC21189g.f69047b.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf < 0) {
            this.f84154c = ".";
        } else {
            this.f84154c = name.substring(0, iLastIndexOf + 1);
            name.substring(0, iLastIndexOf);
        }
    }

    @Override // p933wd.C24683f, p915vd.InterfaceC23740b
    /* JADX INFO: renamed from: a */
    public final String mo30087a(Object obj) {
        String name = obj.getClass().getName();
        String str = this.f84154c;
        return name.startsWith(str) ? name.substring(str.length() - 1) : name;
    }
}
