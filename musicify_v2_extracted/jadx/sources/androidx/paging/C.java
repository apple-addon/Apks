package androidx.paging;

import H.C1151a;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class C<T> {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends C<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T4.D f32453a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32454b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f32455c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f32456d;

        /* JADX INFO: renamed from: androidx.paging.C$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0382a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f32457a;

            static {
                int[] iArr = new int[T4.D.values().length];
                try {
                    iArr[T4.D.APPEND.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[T4.D.PREPEND.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f32457a = iArr;
            }
        }

        public a(T4.D loadType, int i10, int i11, int i12) {
            kotlin.jvm.internal.l.g(loadType, "loadType");
            this.f32453a = loadType;
            this.f32454b = i10;
            this.f32455c = i11;
            this.f32456d = i12;
            if (loadType == T4.D.REFRESH) {
                throw new IllegalArgumentException("Drop load type must be PREPEND or APPEND");
            }
            if (b() > 0) {
                if (i12 < 0) {
                    throw new IllegalArgumentException(F9.c.a(i12, "Invalid placeholdersRemaining ").toString());
                }
            } else {
                throw new IllegalArgumentException(("Drop count must be > 0, but was " + b()).toString());
            }
        }

        public final int b() {
            return (this.f32455c - this.f32454b) + 1;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f32453a == aVar.f32453a && this.f32454b == aVar.f32454b && this.f32455c == aVar.f32455c && this.f32456d == aVar.f32456d;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f32456d) + I.W.a(this.f32455c, I.W.a(this.f32454b, this.f32453a.hashCode() * 31, 31), 31);
        }

        public final String toString() {
            String str;
            int i10 = C0382a.f32457a[this.f32453a.ordinal()];
            if (i10 == 1) {
                str = TtmlNode.END;
            } else {
                if (i10 != 2) {
                    throw new IllegalArgumentException("Drop load type must be PREPEND or APPEND");
                }
                str = "front";
            }
            StringBuilder sbH = C1151a.h("PageEvent.Drop from the ", str, " (\n                    |   minPageOffset: ");
            sbH.append(this.f32454b);
            sbH.append("\n                    |   maxPageOffset: ");
            sbH.append(this.f32455c);
            sbH.append("\n                    |   placeholdersRemaining: ");
            sbH.append(this.f32456d);
            sbH.append("\n                    |)");
            return Gj.s.m(sbH.toString());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> extends C<T> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final b<Object> f32458g;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T4.D f32459a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<n0<T>> f32460b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f32461c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f32462d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final C2951y f32463e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final C2951y f32464f;

        static {
            List listL = Bd.c.l(n0.f32825e);
            AbstractC2950x.c cVar = AbstractC2950x.c.f32877c;
            AbstractC2950x.c cVar2 = AbstractC2950x.c.f32876b;
            f32458g = new b<>(T4.D.REFRESH, listL, 0, 0, new C2951y(cVar, cVar2, cVar2), null);
        }

        public b(T4.D d10, List<n0<T>> list, int i10, int i11, C2951y c2951y, C2951y c2951y2) {
            this.f32459a = d10;
            this.f32460b = list;
            this.f32461c = i10;
            this.f32462d = i11;
            this.f32463e = c2951y;
            this.f32464f = c2951y2;
            if (d10 != T4.D.APPEND && i10 < 0) {
                throw new IllegalArgumentException(F9.c.a(i10, "Prepend insert defining placeholdersBefore must be > 0, but was ").toString());
            }
            if (d10 != T4.D.PREPEND && i11 < 0) {
                throw new IllegalArgumentException(F9.c.a(i11, "Append insert defining placeholdersAfter must be > 0, but was ").toString());
            }
            if (d10 == T4.D.REFRESH && list.isEmpty()) {
                throw new IllegalArgumentException("Cannot create a REFRESH Insert event with no TransformablePages as this could permanently stall pagination. Note that this check does not prevent empty LoadResults and is instead usually an indication of an internal error in Paging itself.");
            }
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0082  */
        /* JADX WARN: Code duplicated, block: B:20:0x00ab  */
        /* JADX WARN: Code duplicated, block: B:22:0x00d6 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:23:0x00d7  */
        /* JADX WARN: Code duplicated, block: B:25:0x00e8  */
        /* JADX WARN: Code duplicated, block: B:7:0x0017  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0082 -> B:18:0x00a5). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00d7 -> B:24:0x00df). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // androidx.paging.C
        public final java.lang.Object a(E7.n r18, kotlin.coroutines.Continuation r19) {
            /*
                Method dump skipped, instruction units count: 271
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.C.b.a(E7.n, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f32459a == bVar.f32459a && kotlin.jvm.internal.l.c(this.f32460b, bVar.f32460b) && this.f32461c == bVar.f32461c && this.f32462d == bVar.f32462d && kotlin.jvm.internal.l.c(this.f32463e, bVar.f32463e) && kotlin.jvm.internal.l.c(this.f32464f, bVar.f32464f);
        }

        public final int hashCode() {
            int iHashCode = (this.f32463e.hashCode() + I.W.a(this.f32462d, I.W.a(this.f32461c, F9.i.d(this.f32459a.hashCode() * 31, 31, this.f32460b), 31), 31)) * 31;
            C2951y c2951y = this.f32464f;
            return iHashCode + (c2951y == null ? 0 : c2951y.hashCode());
        }

        public final String toString() {
            List<T> list;
            List<T> list2;
            List<n0<T>> list3 = this.f32460b;
            Iterator<T> it = list3.iterator();
            int size = 0;
            while (it.hasNext()) {
                size += ((n0) it.next()).f32827b.size();
            }
            int i10 = this.f32461c;
            String strValueOf = i10 != -1 ? String.valueOf(i10) : "none";
            int i11 = this.f32462d;
            String strValueOf2 = i11 != -1 ? String.valueOf(i11) : "none";
            StringBuilder sb2 = new StringBuilder("PageEvent.Insert for ");
            sb2.append(this.f32459a);
            sb2.append(", with ");
            sb2.append(size);
            sb2.append(" items (\n                    |   first item: ");
            n0 n0Var = (n0) p042bi.v.d0(list3);
            Object objM0 = null;
            sb2.append((n0Var == null || (list2 = n0Var.f32827b) == null) ? null : p042bi.v.d0(list2));
            sb2.append("\n                    |   last item: ");
            n0 n0Var2 = (n0) p042bi.v.m0(list3);
            if (n0Var2 != null && (list = n0Var2.f32827b) != null) {
                objM0 = p042bi.v.m0(list);
            }
            sb2.append(objM0);
            sb2.append("\n                    |   placeholdersBefore: ");
            sb2.append(strValueOf);
            sb2.append("\n                    |   placeholdersAfter: ");
            sb2.append(strValueOf2);
            sb2.append("\n                    |   sourceLoadStates: ");
            sb2.append(this.f32463e);
            sb2.append("\n                    ");
            String string = sb2.toString();
            C2951y c2951y = this.f32464f;
            if (c2951y != null) {
                string = string + "|   mediatorLoadStates: " + c2951y + '\n';
            }
            return Gj.s.m(string + "|)");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> extends C<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C2951y f32465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C2951y f32466b;

        public c(C2951y source, C2951y c2951y) {
            kotlin.jvm.internal.l.g(source, "source");
            this.f32465a = source;
            this.f32466b = c2951y;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return kotlin.jvm.internal.l.c(this.f32465a, cVar.f32465a) && kotlin.jvm.internal.l.c(this.f32466b, cVar.f32466b);
        }

        public final int hashCode() {
            int iHashCode = this.f32465a.hashCode() * 31;
            C2951y c2951y = this.f32466b;
            return iHashCode + (c2951y == null ? 0 : c2951y.hashCode());
        }

        public final String toString() {
            String str = "PageEvent.LoadStateUpdate (\n                    |   sourceLoadStates: " + this.f32465a + "\n                    ";
            C2951y c2951y = this.f32466b;
            if (c2951y != null) {
                str = str + "|   mediatorLoadStates: " + c2951y + '\n';
            }
            return Gj.s.m(str + "|)");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> extends C<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<T> f32467a;

        public d(List data) {
            kotlin.jvm.internal.l.g(data, "data");
            this.f32467a = data;
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0064  */
        /* JADX WARN: Code duplicated, block: B:19:0x007d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:20:0x007e  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x007e -> B:21:0x0084). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // androidx.paging.C
        public final java.lang.Object a(E7.n r8, kotlin.coroutines.Continuation r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof androidx.paging.E
                if (r0 == 0) goto L13
                r0 = r9
                androidx.paging.E r0 = (androidx.paging.E) r0
                int r1 = r0.f32488h
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f32488h = r1
                goto L1a
            L13:
                androidx.paging.E r0 = new androidx.paging.E
                gi.c r9 = (p150gi.c) r9
                r0.<init>(r7, r9)
            L1a:
                java.lang.Object r9 = r0.f32486f
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f32488h
                r3 = 1
                if (r2 == 0) goto L43
                if (r2 != r3) goto L3b
                java.util.Collection r7 = r0.f32485e
                java.util.Collection r7 = (java.util.Collection) r7
                java.util.Iterator r8 = r0.f32484d
                java.util.Collection r2 = r0.f32483c
                java.util.Collection r2 = (java.util.Collection) r2
                oi.p r4 = r0.f32482b
                androidx.paging.C$d r5 = r0.f32481a
                p020ai.r.b(r9)
                r6 = r0
                r0 = r8
                r8 = r5
                r5 = r6
                goto L84
            L3b:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L43:
                p020ai.r.b(r9)
                java.util.List<T> r9 = r7.f32467a
                java.lang.Iterable r9 = (java.lang.Iterable) r9
                java.util.ArrayList r2 = new java.util.ArrayList
                r4 = 10
                int r4 = p042bi.p.A(r9, r4)
                r2.<init>(r4)
                java.util.Iterator r9 = r9.iterator()
                r6 = r8
                r8 = r7
                r7 = r2
                r2 = r0
                r0 = r6
            L5e:
                boolean r4 = r9.hasNext()
                if (r4 == 0) goto L8c
                java.lang.Object r4 = r9.next()
                r2.f32481a = r8
                r2.f32482b = r0
                r5 = r7
                java.util.Collection r5 = (java.util.Collection) r5
                r2.f32483c = r5
                r2.f32484d = r9
                r2.f32485e = r5
                r2.f32488h = r3
                java.lang.Object r4 = r0.invoke(r4, r2)
                if (r4 != r1) goto L7e
                return r1
            L7e:
                r5 = r0
                r0 = r9
                r9 = r4
                r4 = r5
                r5 = r2
                r2 = r7
            L84:
                r7.add(r9)
                r9 = r0
                r7 = r2
                r0 = r4
                r2 = r5
                goto L5e
            L8c:
                java.util.List r7 = (java.util.List) r7
                r8.getClass()
                androidx.paging.C$d r8 = new androidx.paging.C$d
                r8.<init>(r7)
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.C.d.a(E7.n, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof d) {
                return kotlin.jvm.internal.l.c(this.f32467a, ((d) obj).f32467a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f32467a.hashCode() * 961;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("PageEvent.StaticList with ");
            List<T> list = this.f32467a;
            sb2.append(list.size());
            sb2.append(" items (\n                    |   first item: ");
            sb2.append(p042bi.v.d0(list));
            sb2.append("\n                    |   last item: ");
            sb2.append(p042bi.v.m0(list));
            sb2.append("\n                    |   sourceLoadStates: null\n                    ");
            return Gj.s.m(sb2.toString() + "|)");
        }
    }

    public Object a(E7.n nVar, Continuation continuation) {
        return this;
    }
}
