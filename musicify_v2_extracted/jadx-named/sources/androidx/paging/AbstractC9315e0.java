package androidx.paging;

import ai.InterfaceC8527d;
import com.apple.android.music.library3.C12957W;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p118F9.C1357c;
import p292Nj.C4111l;
import p402T4.EnumC6285D;

/* JADX INFO: renamed from: androidx.paging.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC8527d
public abstract class AbstractC9315e0<T> extends AbstractC9320h<Integer, T> {

    /* JADX INFO: renamed from: androidx.paging.e0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<T> {
        /* JADX INFO: renamed from: a */
        public abstract void mo13195a(int i10, List list);

        /* JADX INFO: renamed from: b */
        public abstract void mo13196b(int i10, List list);
    }

    /* JADX INFO: renamed from: androidx.paging.e0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final int f33212a;

        /* JADX INFO: renamed from: b */
        public final int f33213b;

        /* JADX INFO: renamed from: c */
        public final int f33214c;

        /* JADX INFO: renamed from: d */
        public final boolean f33215d;

        public b(int i10, int i11, int i12, boolean z10) {
            this.f33212a = i10;
            this.f33213b = i11;
            this.f33214c = i12;
            this.f33215d = z10;
            if (i10 < 0) {
                throw new IllegalStateException(C1357c.m2282a(i10, "invalid start position: ").toString());
            }
            if (i11 < 0) {
                throw new IllegalStateException(C1357c.m2282a(i11, "invalid load size: ").toString());
            }
            if (i12 < 0) {
                throw new IllegalStateException(C1357c.m2282a(i12, "invalid page size: ").toString());
            }
        }
    }

    /* JADX INFO: renamed from: androidx.paging.e0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c<T> {
        /* JADX INFO: renamed from: a */
        public abstract void mo13197a(List<? extends T> list);
    }

    /* JADX INFO: renamed from: androidx.paging.e0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a */
        public final int f33216a;

        /* JADX INFO: renamed from: b */
        public final int f33217b;

        public d(int i10, int i11) {
            this.f33216a = i10;
            this.f33217b = i11;
        }
    }

    public AbstractC9315e0() {
        super(AbstractC9320h.d.POSITIONAL);
    }

    @Override // androidx.paging.AbstractC9320h
    /* JADX INFO: renamed from: b */
    public final Integer mo13147b(Object obj) {
        throw new IllegalStateException("Cannot get key by item in positionalDataSource");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.paging.AbstractC9320h
    /* JADX INFO: renamed from: e */
    public final Object mo13148e(AbstractC9320h.e eVar, AbstractC18775c abstractC18775c) throws Throwable {
        EnumC6285D enumC6285D = eVar.f33251a;
        EnumC6285D enumC6285D2 = EnumC6285D.REFRESH;
        K k10 = eVar.f33252b;
        int iMin = eVar.f33255e;
        if (enumC6285D != enumC6285D2) {
            C19981l.m26522d(k10);
            int iIntValue = ((Number) k10).intValue();
            if (eVar.f33251a == EnumC6285D.PREPEND) {
                iMin = Math.min(iMin, iIntValue);
                iIntValue -= iMin;
            }
            d dVar = new d(iIntValue, iMin);
            C4111l c4111l = new C4111l(1, C12957W.m16698c(abstractC18775c));
            c4111l.m6245s();
            mo10781h(dVar, new C9319g0(dVar, this, c4111l));
            Object objM6244r = c4111l.m6244r();
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            return objM6244r;
        }
        int iMax = 0;
        boolean z10 = eVar.f33254d;
        int iMax2 = eVar.f33253c;
        if (k10 != 0) {
            int iIntValue2 = ((Number) k10).intValue();
            if (z10) {
                iMax2 = Math.max(iMax2 / iMin, 2) * iMin;
                iMax = Math.max(0, ((iIntValue2 - (iMax2 / 2)) / iMin) * iMin);
            } else {
                iMax = Math.max(0, iIntValue2 - (iMax2 / 2));
            }
        }
        b bVar = new b(iMax, iMax2, iMin, z10);
        C4111l c4111l2 = new C4111l(1, C12957W.m16698c(abstractC18775c));
        c4111l2.m6245s();
        mo10780g(bVar, new C9317f0(this, c4111l2, bVar));
        Object objM6244r2 = c4111l2.m6244r();
        EnumC18475a enumC18475a2 = EnumC18475a.COROUTINE_SUSPENDED;
        return objM6244r2;
    }

    /* JADX INFO: renamed from: g */
    public abstract void mo10780g(b bVar, a<T> aVar);

    /* JADX INFO: renamed from: h */
    public abstract void mo10781h(d dVar, c<T> cVar);
}
