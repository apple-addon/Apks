package androidx.paging;

import bi.C10083v;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p095E7.C1017n;
import p118F9.C1357c;
import p118F9.C1363i;
import p149Gj.C1728s;
import p150H.C1787a;
import p170I.C2084W;
import p402T4.EnumC6285D;

/* JADX INFO: renamed from: androidx.paging.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9281C<T> {

    /* JADX INFO: renamed from: androidx.paging.C$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AbstractC9281C<T> {

        /* JADX INFO: renamed from: a */
        public final EnumC6285D f32946a;

        /* JADX INFO: renamed from: b */
        public final int f32947b;

        /* JADX INFO: renamed from: c */
        public final int f32948c;

        /* JADX INFO: renamed from: d */
        public final int f32949d;

        /* JADX INFO: renamed from: androidx.paging.C$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C26101a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f32950a;

            static {
                int[] iArr = new int[EnumC6285D.values().length];
                try {
                    iArr[EnumC6285D.APPEND.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC6285D.PREPEND.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f32950a = iArr;
            }
        }

        public a(EnumC6285D loadType, int i10, int i11, int i12) {
            C19981l.m26525g(loadType, "loadType");
            this.f32946a = loadType;
            this.f32947b = i10;
            this.f32948c = i11;
            this.f32949d = i12;
            if (loadType == EnumC6285D.REFRESH) {
                throw new IllegalArgumentException("Drop load type must be PREPEND or APPEND");
            }
            if (m13125b() > 0) {
                if (i12 < 0) {
                    throw new IllegalArgumentException(C1357c.m2282a(i12, "Invalid placeholdersRemaining ").toString());
                }
            } else {
                throw new IllegalArgumentException(("Drop count must be > 0, but was " + m13125b()).toString());
            }
        }

        /* JADX INFO: renamed from: b */
        public final int m13125b() {
            return (this.f32948c - this.f32947b) + 1;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f32946a == aVar.f32946a && this.f32947b == aVar.f32947b && this.f32948c == aVar.f32948c && this.f32949d == aVar.f32949d;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f32949d) + C2084W.m3470a(this.f32948c, C2084W.m3470a(this.f32947b, this.f32946a.hashCode() * 31, 31), 31);
        }

        public final String toString() {
            String str;
            int i10 = C26101a.f32950a[this.f32946a.ordinal()];
            if (i10 == 1) {
                str = TtmlNode.END;
            } else {
                if (i10 != 2) {
                    throw new IllegalArgumentException("Drop load type must be PREPEND or APPEND");
                }
                str = "front";
            }
            StringBuilder sbM3022h = C1787a.m3022h("PageEvent.Drop from the ", str, " (\n                    |   minPageOffset: ");
            sbM3022h.append(this.f32947b);
            sbM3022h.append("\n                    |   maxPageOffset: ");
            sbM3022h.append(this.f32948c);
            sbM3022h.append("\n                    |   placeholdersRemaining: ");
            sbM3022h.append(this.f32949d);
            sbM3022h.append("\n                    |)");
            return C1728s.m2963m(sbM3022h.toString());
        }
    }

    /* JADX INFO: renamed from: androidx.paging.C$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> extends AbstractC9281C<T> {

        /* JADX INFO: renamed from: g */
        public static final b<Object> f32951g;

        /* JADX INFO: renamed from: a */
        public final EnumC6285D f32952a;

        /* JADX INFO: renamed from: b */
        public final List<C9333n0<T>> f32953b;

        /* JADX INFO: renamed from: c */
        public final int f32954c;

        /* JADX INFO: renamed from: d */
        public final int f32955d;

        /* JADX INFO: renamed from: e */
        public final C9346y f32956e;

        /* JADX INFO: renamed from: f */
        public final C9346y f32957f;

        static {
            List listM568l = C0354c.m568l(C9333n0.f33325e);
            AbstractC9345x.c cVar = AbstractC9345x.c.f33377c;
            AbstractC9345x.c cVar2 = AbstractC9345x.c.f33376b;
            f32951g = new b<>(EnumC6285D.REFRESH, listM568l, 0, 0, new C9346y(cVar, cVar2, cVar2), null);
        }

        public b(EnumC6285D enumC6285D, List<C9333n0<T>> list, int i10, int i11, C9346y c9346y, C9346y c9346y2) {
            this.f32952a = enumC6285D;
            this.f32953b = list;
            this.f32954c = i10;
            this.f32955d = i11;
            this.f32956e = c9346y;
            this.f32957f = c9346y2;
            if (enumC6285D != EnumC6285D.APPEND && i10 < 0) {
                throw new IllegalArgumentException(C1357c.m2282a(i10, "Prepend insert defining placeholdersBefore must be > 0, but was ").toString());
            }
            if (enumC6285D != EnumC6285D.PREPEND && i11 < 0) {
                throw new IllegalArgumentException(C1357c.m2282a(i11, "Append insert defining placeholdersAfter must be > 0, but was ").toString());
            }
            if (enumC6285D == EnumC6285D.REFRESH && list.isEmpty()) {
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
        @Override // androidx.paging.AbstractC9281C
        /* JADX INFO: renamed from: a */
        public final java.lang.Object mo13124a(p095E7.C1017n r18, kotlin.coroutines.Continuation r19) {
            /*
                Method dump skipped, instruction units count: 271
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.AbstractC9281C.b.mo13124a(E7.n, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f32952a == bVar.f32952a && C19981l.m26521c(this.f32953b, bVar.f32953b) && this.f32954c == bVar.f32954c && this.f32955d == bVar.f32955d && C19981l.m26521c(this.f32956e, bVar.f32956e) && C19981l.m26521c(this.f32957f, bVar.f32957f);
        }

        public final int hashCode() {
            int iHashCode = (this.f32956e.hashCode() + C2084W.m3470a(this.f32955d, C2084W.m3470a(this.f32954c, C1363i.m2293d(this.f32952a.hashCode() * 31, 31, this.f32953b), 31), 31)) * 31;
            C9346y c9346y = this.f32957f;
            return iHashCode + (c9346y == null ? 0 : c9346y.hashCode());
        }

        public final String toString() {
            List<T> list;
            List<T> list2;
            List<C9333n0<T>> list3 = this.f32953b;
            Iterator<T> it = list3.iterator();
            int size = 0;
            while (it.hasNext()) {
                size += ((C9333n0) it.next()).f33327b.size();
            }
            int i10 = this.f32954c;
            String strValueOf = i10 != -1 ? String.valueOf(i10) : "none";
            int i11 = this.f32955d;
            String strValueOf2 = i11 != -1 ? String.valueOf(i11) : "none";
            StringBuilder sb2 = new StringBuilder("PageEvent.Insert for ");
            sb2.append(this.f32952a);
            sb2.append(", with ");
            sb2.append(size);
            sb2.append(" items (\n                    |   first item: ");
            C9333n0 c9333n0 = (C9333n0) C10083v.m14448d0(list3);
            Object objM14457m0 = null;
            sb2.append((c9333n0 == null || (list2 = c9333n0.f33327b) == null) ? null : C10083v.m14448d0(list2));
            sb2.append("\n                    |   last item: ");
            C9333n0 c9333n1 = (C9333n0) C10083v.m14457m0(list3);
            if (c9333n1 != null && (list = c9333n1.f33327b) != null) {
                objM14457m0 = C10083v.m14457m0(list);
            }
            sb2.append(objM14457m0);
            sb2.append("\n                    |   placeholdersBefore: ");
            sb2.append(strValueOf);
            sb2.append("\n                    |   placeholdersAfter: ");
            sb2.append(strValueOf2);
            sb2.append("\n                    |   sourceLoadStates: ");
            sb2.append(this.f32956e);
            sb2.append("\n                    ");
            String string = sb2.toString();
            C9346y c9346y = this.f32957f;
            if (c9346y != null) {
                string = string + "|   mediatorLoadStates: " + c9346y + '\n';
            }
            return C1728s.m2963m(string + "|)");
        }
    }

    /* JADX INFO: renamed from: androidx.paging.C$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> extends AbstractC9281C<T> {

        /* JADX INFO: renamed from: a */
        public final C9346y f32958a;

        /* JADX INFO: renamed from: b */
        public final C9346y f32959b;

        public c(C9346y source, C9346y c9346y) {
            C19981l.m26525g(source, "source");
            this.f32958a = source;
            this.f32959b = c9346y;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return C19981l.m26521c(this.f32958a, cVar.f32958a) && C19981l.m26521c(this.f32959b, cVar.f32959b);
        }

        public final int hashCode() {
            int iHashCode = this.f32958a.hashCode() * 31;
            C9346y c9346y = this.f32959b;
            return iHashCode + (c9346y == null ? 0 : c9346y.hashCode());
        }

        public final String toString() {
            String str = "PageEvent.LoadStateUpdate (\n                    |   sourceLoadStates: " + this.f32958a + "\n                    ";
            C9346y c9346y = this.f32959b;
            if (c9346y != null) {
                str = str + "|   mediatorLoadStates: " + c9346y + '\n';
            }
            return C1728s.m2963m(str + "|)");
        }
    }

    /* JADX INFO: renamed from: androidx.paging.C$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d<T> extends AbstractC9281C<T> {

        /* JADX INFO: renamed from: a */
        public final List<T> f32960a;

        public d(List data) {
            C19981l.m26525g(data, "data");
            this.f32960a = data;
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
        @Override // androidx.paging.AbstractC9281C
        /* JADX INFO: renamed from: a */
        public final java.lang.Object mo13124a(p095E7.C1017n r8, kotlin.coroutines.Continuation r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof androidx.paging.C9283E
                if (r0 == 0) goto L13
                r0 = r9
                androidx.paging.E r0 = (androidx.paging.C9283E) r0
                int r1 = r0.f32982h
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f32982h = r1
                goto L1a
            L13:
                androidx.paging.E r0 = new androidx.paging.E
                gi.c r9 = (gi.AbstractC18775c) r9
                r0.<init>(r7, r9)
            L1a:
                java.lang.Object r9 = r0.f32980f
                fi.a r1 = fi.EnumC18475a.COROUTINE_SUSPENDED
                int r2 = r0.f32982h
                r3 = 1
                if (r2 == 0) goto L43
                if (r2 != r3) goto L3b
                java.util.Collection r7 = r0.f32979e
                java.util.Collection r7 = (java.util.Collection) r7
                java.util.Iterator r8 = r0.f32978d
                java.util.Collection r2 = r0.f32977c
                java.util.Collection r2 = (java.util.Collection) r2
                oi.p r4 = r0.f32976b
                androidx.paging.C$d r5 = r0.f32975a
                ai.C8541r.m11034b(r9)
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
                ai.C8541r.m11034b(r9)
                java.util.List<T> r9 = r7.f32960a
                java.lang.Iterable r9 = (java.lang.Iterable) r9
                java.util.ArrayList r2 = new java.util.ArrayList
                r4 = 10
                int r4 = bi.C10077p.m14397A(r9, r4)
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
                r2.f32975a = r8
                r2.f32976b = r0
                r5 = r7
                java.util.Collection r5 = (java.util.Collection) r5
                r2.f32977c = r5
                r2.f32978d = r9
                r2.f32979e = r5
                r2.f32982h = r3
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.AbstractC9281C.d.mo13124a(E7.n, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof d) {
                return C19981l.m26521c(this.f32960a, ((d) obj).f32960a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f32960a.hashCode() * 961;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("PageEvent.StaticList with ");
            List<T> list = this.f32960a;
            sb2.append(list.size());
            sb2.append(" items (\n                    |   first item: ");
            sb2.append(C10083v.m14448d0(list));
            sb2.append("\n                    |   last item: ");
            sb2.append(C10083v.m14457m0(list));
            sb2.append("\n                    |   sourceLoadStates: null\n                    ");
            return C1728s.m2963m(sb2.toString() + "|)");
        }
    }

    /* JADX INFO: renamed from: a */
    public Object mo13124a(C1017n c1017n, Continuation continuation) {
        return this;
    }
}
