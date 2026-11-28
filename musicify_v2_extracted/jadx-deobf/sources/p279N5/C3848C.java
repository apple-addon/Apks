package p279N5;

import android.text.TextUtils;
import de.AbstractC18125f;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p258M5.AbstractC3617E;
import p258M5.AbstractC3639r;
import p258M5.C3644w;
import p258M5.C3647z;
import p258M5.EnumC3631j;
import p258M5.InterfaceC3643v;

/* JADX INFO: renamed from: N5.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3848C extends AbstractC18125f {

    /* JADX INFO: renamed from: b */
    public final C3870Z f13140b;

    /* JADX INFO: renamed from: c */
    public final String f13141c;

    /* JADX INFO: renamed from: d */
    public final EnumC3631j f13142d;

    /* JADX INFO: renamed from: e */
    public final List<? extends AbstractC3617E> f13143e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f13144f;

    /* JADX INFO: renamed from: g */
    public final ArrayList f13145g;

    /* JADX INFO: renamed from: h */
    public boolean f13146h;

    /* JADX INFO: renamed from: j */
    public C3644w f13147j;

    static {
        AbstractC3639r.m5644b("WorkContinuationImpl");
    }

    public C3848C() {
        throw null;
    }

    public C3848C(C3870Z c3870z, String str, EnumC3631j enumC3631j, List list) {
        super(4);
        this.f13140b = c3870z;
        this.f13141c = str;
        this.f13142d = enumC3631j;
        this.f13143e = list;
        this.f13144f = new ArrayList(list.size());
        this.f13145g = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (enumC3631j == EnumC3631j.REPLACE && ((AbstractC3617E) list.get(i10)).f12393b.f22472u != Long.MAX_VALUE) {
                throw new IllegalArgumentException("Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP");
            }
            String string = ((AbstractC3617E) list.get(i10)).f12392a.toString();
            C19981l.m26524f(string, "toString(...)");
            this.f13144f.add(string);
            this.f13145g.add(string);
        }
    }

    /* JADX INFO: renamed from: i1 */
    public static HashSet m5942i1(C3848C c3848c) {
        HashSet hashSet = new HashSet();
        c3848c.getClass();
        return hashSet;
    }

    /* JADX INFO: renamed from: h1 */
    public final InterfaceC3643v m5943h1() {
        if (this.f13146h) {
            AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
            TextUtils.join(", ", this.f13144f);
            abstractC3639rM5643a.getClass();
        } else {
            C3870Z c3870z = this.f13140b;
            this.f13147j = C3647z.m5645a(c3870z.f13174b.f34582m, "EnqueueRunnable_" + this.f13142d.name(), c3870z.f13176d.mo9553b(), new C3847B(this, 0));
        }
        return this.f13147j;
    }
}
