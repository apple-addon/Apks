package p984z0;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p108F.C1175B;
import p108F.C1176C;
import p274N0.InterfaceC3789e;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: z0.l1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25600l1 implements InterfaceC3789e, Iterable<Object>, InterfaceC21665a {

    /* JADX INFO: renamed from: b */
    public int f87978b;

    /* JADX INFO: renamed from: d */
    public int f87980d;

    /* JADX INFO: renamed from: e */
    public int f87981e;

    /* JADX INFO: renamed from: g */
    public boolean f87983g;

    /* JADX INFO: renamed from: h */
    public int f87984h;

    /* JADX INFO: renamed from: k */
    public HashMap<C25565a, C25566a0> f87986k;

    /* JADX INFO: renamed from: l */
    public C1175B<C1176C> f87987l;

    /* JADX INFO: renamed from: a */
    public int[] f87977a = new int[0];

    /* JADX INFO: renamed from: c */
    public Object[] f87979c = new Object[0];

    /* JADX INFO: renamed from: f */
    public final Object f87982f = new Object();

    /* JADX INFO: renamed from: j */
    public ArrayList<C25565a> f87985j = new ArrayList<>();

    /* JADX INFO: renamed from: d */
    public final int m31787d(C25565a c25565a) {
        if (this.f87983g) {
            C25628v.m31960a("Use active SlotWriter to determine anchor location instead");
        }
        if (!c25565a.m31761a()) {
            C25535K0.m31694a("Anchor refers to a group that was removed");
        }
        return c25565a.f87904a;
    }

    /* JADX INFO: renamed from: e */
    public final void m31788e() {
        this.f87986k = new HashMap<>();
    }

    /* JADX INFO: renamed from: f */
    public final C25597k1 m31789f() {
        if (this.f87983g) {
            throw new IllegalStateException("Cannot read while a writer is pending");
        }
        this.f87981e++;
        return new C25597k1(this);
    }

    /* JADX INFO: renamed from: g */
    public final C25609o1 m31790g() {
        if (this.f87983g) {
            C25628v.m31960a("Cannot start a writer when another writer is pending");
        }
        if (this.f87981e > 0) {
            C25628v.m31960a("Cannot start a writer when a reader is pending");
        }
        this.f87983g = true;
        this.f87984h++;
        return new C25609o1(this);
    }

    @Override // java.lang.Iterable
    public final Iterator<Object> iterator() {
        return new C25563Z(this, 0, this.f87978b);
    }

    /* JADX INFO: renamed from: q */
    public final boolean m31791q(C25565a c25565a) {
        int iM31841e;
        return c25565a.m31761a() && (iM31841e = C25606n1.m31841e(this.f87985j, c25565a.f87904a, this.f87978b)) >= 0 && C19981l.m26521c(this.f87985j.get(iM31841e), c25565a);
    }

    /* JADX INFO: renamed from: s */
    public final C25566a0 m31792s(int i10) {
        int i11;
        ArrayList<C25565a> arrayList;
        int iM31841e;
        HashMap<C25565a, C25566a0> map = this.f87986k;
        if (map != null) {
            if (this.f87983g) {
                C25628v.m31960a("use active SlotWriter to crate an anchor for location instead");
            }
            C25565a c25565a = (i10 < 0 || i10 >= (i11 = this.f87978b) || (iM31841e = C25606n1.m31841e((arrayList = this.f87985j), i10, i11)) < 0) ? null : arrayList.get(iM31841e);
            if (c25565a != null) {
                return map.get(c25565a);
            }
        }
        return null;
    }
}
