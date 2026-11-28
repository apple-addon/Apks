package androidx.paging;

import bi.C10073l;
import bi.C10083v;
import bi.C10085x;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p315P0.C4569o;
import p402T4.EnumC6285D;
import p902ui.C23534e;

/* JADX INFO: renamed from: androidx.paging.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9328l<T> {

    /* JADX INFO: renamed from: a */
    public int f33296a;

    /* JADX INFO: renamed from: b */
    public int f33297b;

    /* JADX INFO: renamed from: c */
    public final C10073l<C9333n0<T>> f33298c = new C10073l<>();

    /* JADX INFO: renamed from: d */
    public final C9280B f33299d = new C9280B();

    /* JADX INFO: renamed from: e */
    public C9346y f33300e;

    /* JADX INFO: renamed from: f */
    public boolean f33301f;

    /* JADX INFO: renamed from: androidx.paging.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f33302a;

        static {
            int[] iArr = new int[EnumC6285D.values().length];
            try {
                iArr[EnumC6285D.PREPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6285D.APPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6285D.REFRESH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f33302a = iArr;
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /* JADX INFO: renamed from: a */
    public final void m13214a(AbstractC9281C<T> event) {
        C19981l.m26525g(event, "event");
        this.f33301f = true;
        boolean z10 = event instanceof AbstractC9281C.b;
        int i10 = 0;
        C10073l<C9333n0<T>> c10073l = this.f33298c;
        C9280B c9280b = this.f33299d;
        if (z10) {
            AbstractC9281C.b bVar = (AbstractC9281C.b) event;
            c9280b.m13122c(bVar.f32956e);
            this.f33300e = bVar.f32957f;
            int i11 = a.f33302a[bVar.f32952a.ordinal()];
            int i12 = bVar.f32954c;
            List<C9333n0<T>> list = bVar.f32953b;
            if (i11 == 1) {
                this.f33296a = i12;
                int size = list.size() - 1;
                C23534e c23534e = new C23534e(size, C4569o.m6870k(size, 0, -1), -1);
                while (c23534e.f78737c) {
                    c10073l.addFirst(list.get(c23534e.mo2110a()));
                }
                return;
            }
            int i13 = bVar.f32955d;
            if (i11 == 2) {
                this.f33297b = i13;
                c10073l.addAll(list);
                return;
            } else {
                if (i11 != 3) {
                    return;
                }
                c10073l.clear();
                this.f33297b = i13;
                this.f33296a = i12;
                c10073l.addAll(list);
                return;
            }
        }
        if (!(event instanceof AbstractC9281C.a)) {
            if (event instanceof AbstractC9281C.c) {
                AbstractC9281C.c cVar = (AbstractC9281C.c) event;
                c9280b.m13122c(cVar.f32958a);
                this.f33300e = cVar.f32959b;
                return;
            } else {
                if (event instanceof AbstractC9281C.d) {
                    c10073l.clear();
                    this.f33297b = 0;
                    this.f33296a = 0;
                    c10073l.addLast(new C9333n0<>(0, ((AbstractC9281C.d) event).f32960a));
                    return;
                }
                return;
            }
        }
        AbstractC9281C.a aVar = (AbstractC9281C.a) event;
        AbstractC9345x.c cVar2 = AbstractC9345x.c.f33377c;
        EnumC6285D enumC6285D = aVar.f32946a;
        c9280b.m13121b(enumC6285D, cVar2);
        int i14 = a.f33302a[enumC6285D.ordinal()];
        int i15 = aVar.f32949d;
        if (i14 == 1) {
            this.f33296a = i15;
            int iM13125b = aVar.m13125b();
            while (i10 < iM13125b) {
                c10073l.removeFirst();
                i10++;
            }
            return;
        }
        if (i14 != 2) {
            throw new IllegalArgumentException("Page drop type must be prepend or append");
        }
        this.f33297b = i15;
        int iM13125b2 = aVar.m13125b();
        while (i10 < iM13125b2) {
            c10073l.removeLast();
            i10++;
        }
    }

    /* JADX INFO: renamed from: b */
    public final List<AbstractC9281C<T>> m13215b() {
        if (!this.f33301f) {
            return C10085x.f36819a;
        }
        ArrayList arrayList = new ArrayList();
        C9346y c9346yM13123d = this.f33299d.m13123d();
        C10073l<C9333n0<T>> c10073l = this.f33298c;
        if (c10073l.isEmpty()) {
            arrayList.add(new AbstractC9281C.c(c9346yM13123d, this.f33300e));
            return arrayList;
        }
        AbstractC9281C.b<Object> bVar = AbstractC9281C.b.f32951g;
        arrayList.add(new AbstractC9281C.b(EnumC6285D.REFRESH, C10083v.m14426M0(c10073l), this.f33296a, this.f33297b, c9346yM13123d, this.f33300e));
        return arrayList;
    }
}
