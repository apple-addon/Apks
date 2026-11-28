package p108F;

import com.apple.android.music.library3.librarypin.C13019q;
import gi.AbstractC18780h;
import gi.InterfaceC18777e;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19975f;
import kotlin.jvm.internal.C19981l;
import p128Fj.AbstractC1462k;
import p803oi.InterfaceC21237p;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: F.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1205d<K, V> implements Set<Map.Entry<? extends K, ? extends V>>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final AbstractC1194V<K, V> f3609a;

    /* JADX INFO: renamed from: F.d$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.collection.Entries$iterator$1", m24904f = "ScatterMap.kt", m24905l = {1414}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18780h implements InterfaceC21237p<AbstractC1462k<? super Map.Entry<? extends K, ? extends V>>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public C1205d f3610a;

        /* JADX INFO: renamed from: b */
        public long[] f3611b;

        /* JADX INFO: renamed from: c */
        public int f3612c;

        /* JADX INFO: renamed from: d */
        public int f3613d;

        /* JADX INFO: renamed from: e */
        public int f3614e;

        /* JADX INFO: renamed from: f */
        public int f3615f;

        /* JADX INFO: renamed from: g */
        public long f3616g;

        /* JADX INFO: renamed from: h */
        public int f3617h;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f3618j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C1205d<K, V> f3619k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C1205d<K, V> c1205d, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f3619k = c1205d;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f3619k, continuation);
            aVar.f3618j = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
            return ((a) create((AbstractC1462k) obj, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x004f  */
        /* JADX WARN: Code duplicated, block: B:25:0x00a9  */
        /* JADX WARN: Code duplicated, block: B:27:0x00ac  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004f -> B:14:0x0061). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006a -> B:20:0x0099). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0096 -> B:21:0x009b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00a9 -> B:26:0x00aa). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // gi.AbstractC18773a
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            /*
                r20 = this;
                r0 = r20
                fi.a r1 = fi.EnumC18475a.COROUTINE_SUSPENDED
                int r2 = r0.f3617h
                r3 = 1
                r5 = 8
                if (r2 == 0) goto L2c
                if (r2 != r3) goto L24
                int r2 = r0.f3615f
                int r6 = r0.f3614e
                long r7 = r0.f3616g
                int r9 = r0.f3613d
                int r10 = r0.f3612c
                long[] r11 = r0.f3611b
                F.d r12 = r0.f3610a
                java.lang.Object r13 = r0.f3618j
                Fj.k r13 = (p128Fj.AbstractC1462k) r13
                ai.C8541r.m11034b(r21)
                goto L99
            L24:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L2c:
                ai.C8541r.m11034b(r21)
                java.lang.Object r2 = r0.f3618j
                Fj.k r2 = (p128Fj.AbstractC1462k) r2
                F.d<K, V> r6 = r0.f3619k
                F.V<K, V> r7 = r6.f3609a
                long[] r7 = r7.f3557a
                int r8 = r7.length
                int r8 = r8 + (-2)
                if (r8 < 0) goto Lb0
                r9 = 0
            L3f:
                r10 = r7[r9]
                long r12 = ~r10
                r14 = 7
                long r12 = r12 << r14
                long r12 = r12 & r10
                r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r12 = r12 & r14
                int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
                if (r12 == 0) goto La9
                int r12 = r9 - r8
                int r12 = ~r12
                int r12 = r12 >>> 31
                int r12 = 8 - r12
                r13 = r12
                r12 = r6
                r6 = r13
                r13 = r2
                r2 = 0
                r18 = r10
                r11 = r7
                r10 = r8
                r7 = r18
            L61:
                if (r2 >= r6) goto La1
                r14 = 255(0xff, double:1.26E-321)
                long r14 = r14 & r7
                r16 = 128(0x80, double:6.3E-322)
                int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
                if (r14 >= 0) goto L99
                int r14 = r9 << 3
                int r14 = r14 + r2
                F.x r15 = new F.x
                F.V<K, V> r4 = r12.f3609a
                r17 = r5
                java.lang.Object[] r5 = r4.f3558b
                r5 = r5[r14]
                java.lang.Object[] r4 = r4.f3559c
                r4 = r4[r14]
                r15.<init>(r5, r4)
                r0.f3618j = r13
                r0.f3610a = r12
                r0.f3611b = r11
                r0.f3612c = r10
                r0.f3613d = r9
                r0.f3616g = r7
                r0.f3614e = r6
                r0.f3615f = r2
                r0.f3617h = r3
                fi.a r4 = r13.mo2501a(r15, r0)
                if (r4 != r1) goto L9b
                return r1
            L99:
                r17 = r5
            L9b:
                long r7 = r7 >> r17
                int r2 = r2 + r3
                r5 = r17
                goto L61
            La1:
                r4 = r5
                if (r6 != r4) goto Lb0
                r8 = r10
                r7 = r11
                r6 = r12
                r2 = r13
                goto Laa
            La9:
                r4 = r5
            Laa:
                if (r9 == r8) goto Lb0
                int r9 = r9 + 1
                r5 = r4
                goto L3f
            Lb0:
                kotlin.Unit r0 = kotlin.Unit.f64582a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: p108F.C1205d.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public C1205d(AbstractC1194V<K, V> parent) {
        C19981l.m26525g(parent, "parent");
        this.f3609a = parent;
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection<? extends Map.Entry<? extends K, ? extends V>> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry element = (Map.Entry) obj;
        C19981l.m26525g(element, "element");
        return C19981l.m26521c(this.f3609a.m2072d((K) element.getKey()), element.getValue());
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection<? extends Object> elements) {
        C19981l.m26525g(elements, "elements");
        Collection<? extends Object> collection = elements;
        if (collection.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!C19981l.m26521c(this.f3609a.m2072d((K) entry.getKey()), entry.getValue())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f3609a.m2073e();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator<Map.Entry<K, V>> iterator() {
        return C13019q.m16764l(new a(this, null));
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f3609a.f3561e;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return C19975f.m26517a(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final <T> T[] toArray(T[] array) {
        C19981l.m26525g(array, "array");
        return (T[]) C19975f.m26518b(this, array);
    }
}
