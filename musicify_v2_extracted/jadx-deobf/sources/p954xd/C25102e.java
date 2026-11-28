package p954xd;

import java.lang.reflect.Member;
import java.util.Collections;
import java.util.List;
import p035Bd.C0358g;
import p798od.C21203u;
import p798od.EnumC21196n;
import p898ud.AbstractC23492g;
import p898ud.C23499n;
import p976yd.C25384j;

/* JADX INFO: renamed from: xd.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25102e {

    /* JADX INFO: renamed from: i */
    public static final C25100c[] f85658i = new C25100c[0];

    /* JADX INFO: renamed from: a */
    public final C23499n f85659a;

    /* JADX INFO: renamed from: b */
    public C21203u f85660b;

    /* JADX INFO: renamed from: c */
    public List<C25100c> f85661c = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: d */
    public C25100c[] f85662d;

    /* JADX INFO: renamed from: e */
    public C25098a f85663e;

    /* JADX INFO: renamed from: f */
    public Object f85664f;

    /* JADX INFO: renamed from: g */
    public AbstractC23492g f85665g;

    /* JADX INFO: renamed from: h */
    public C25384j f85666h;

    public C25102e(C23499n c23499n) {
        this.f85659a = c23499n;
    }

    /* JADX INFO: renamed from: a */
    public final C25101d m31209a() {
        C25100c[] c25100cArr;
        List<C25100c> list = this.f85661c;
        if (list == null || list.isEmpty()) {
            if (this.f85663e == null && this.f85666h == null) {
                return null;
            }
            c25100cArr = f85658i;
        } else {
            List<C25100c> list2 = this.f85661c;
            c25100cArr = (C25100c[]) list2.toArray(new C25100c[list2.size()]);
            if (this.f85660b.m29125g(EnumC21196n.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
                for (C25100c c25100c : c25100cArr) {
                    C21203u c21203u = this.f85660b;
                    c25100c.getClass();
                    boolean zM29125g = c21203u.m29125g(EnumC21196n.OVERRIDE_PUBLIC_ACCESS_MODIFIERS);
                    Member memberMo29752j1 = c25100c.f85652h.mo29752j1();
                    if (memberMo29752j1 != null) {
                        C0358g.m579c(memberMo29752j1, zM29125g);
                    }
                }
            }
        }
        C25100c[] c25100cArr2 = this.f85662d;
        if (c25100cArr2 != null && c25100cArr2.length != this.f85661c.size()) {
            throw new IllegalStateException(String.format("Mismatch between `properties` size (%d), `filteredProperties` (%s): should have as many (or `null` for latter)", Integer.valueOf(this.f85661c.size()), Integer.valueOf(this.f85662d.length)));
        }
        C25098a c25098a = this.f85663e;
        if (c25098a != null) {
            boolean zM29125g2 = this.f85660b.m29125g(EnumC21196n.OVERRIDE_PUBLIC_ACCESS_MODIFIERS);
            Member memberMo29752j2 = c25098a.f85634b.mo29752j1();
            if (memberMo29752j2 != null) {
                C0358g.m579c(memberMo29752j2, zM29125g2);
            }
        }
        if (this.f85665g != null && this.f85660b.m29125g(EnumC21196n.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
            AbstractC23492g abstractC23492g = this.f85665g;
            boolean zM29125g3 = this.f85660b.m29125g(EnumC21196n.OVERRIDE_PUBLIC_ACCESS_MODIFIERS);
            Member memberMo29752j3 = abstractC23492g.mo29752j1();
            if (memberMo29752j3 != null) {
                C0358g.m579c(memberMo29752j3, zM29125g3);
            }
        }
        return new C25101d(this.f85659a.f69042a, this, c25100cArr, this.f85662d);
    }
}
