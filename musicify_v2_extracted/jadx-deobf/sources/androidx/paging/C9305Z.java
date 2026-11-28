package androidx.paging;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p150H.C1839x;
import p292Nj.InterfaceC4052G;
import p402T4.C6333n;
import p402T4.EnumC6285D;
import p731k8.C19754V;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: androidx.paging.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.PagingDataPresenter$collectFrom$2$1$2", m24904f = "PagingDataPresenter.kt", m24905l = {141, C13449BR.hasPrevious, C13449BR.hideEllipse, C13449BR.hideSchedule, C13449BR.isFirst, C13449BR.isGreyedOut}, m24906m = "invokeSuspend")
public final class C9305Z extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f33167a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC9281C<Object> f33168b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC9304Y<Object> f33169c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9302W<Object> f33170d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9305Z(AbstractC9281C<Object> abstractC9281C, AbstractC9304Y<Object> abstractC9304Y, C9302W<Object> c9302w, Continuation<? super C9305Z> continuation) {
        super(2, continuation);
        this.f33168b = abstractC9281C;
        this.f33169c = abstractC9304Y;
        this.f33170d = c9302w;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C9305Z(this.f33168b, this.f33169c, this.f33170d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C9305Z) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x009b  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b6 A[PHI: r9
      0x00b6: PHI (r9v4 androidx.paging.Z) = (r9v0 androidx.paging.Z), (r9v0 androidx.paging.Z), (r9v5 androidx.paging.Z) binds: [B:25:0x00a9, B:27:0x00b2, B:9:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:69:0x0168  */
    /* JADX WARN: Code duplicated, block: B:71:0x016e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0182  */
    /* JADX WARN: Code duplicated, block: B:76:0x0186  */
    /* JADX WARN: Code duplicated, block: B:78:0x0196  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a0 A[PHI: r9
      0x01a0: PHI (r9v8 androidx.paging.Z) = (r9v0 androidx.paging.Z), (r9v0 androidx.paging.Z), (r9v9 androidx.paging.Z) binds: [B:77:0x0194, B:79:0x019d, B:7:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:85:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:87:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:94:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:97:0x0200 A[LOOP:0: B:95:0x01fa->B:97:0x0200, LOOP_END] */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0069, code lost:
    
        if (androidx.paging.AbstractC9304Y.m13186a(r3, r4, 0, 0, false, null, null, r10, r12) == r0) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0095, code lost:
    
        if (androidx.paging.AbstractC9304Y.m13186a(r1, r2, r3, r4, true, r6, r7, r8, r9) == r0) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c6, code lost:
    
        if (r12.mo8961b() == r0) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01b0, code lost:
    
        if (r12.mo8961b() == r0) goto L83;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C9305Z c9305z;
        AbstractC9304Y<Object> abstractC9304Y;
        C9284F.b bVar;
        AbstractC9281C<Object> abstractC9281C;
        Iterator<InterfaceC21222a<Unit>> it;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        boolean z10 = true;
        switch (this.f33167a) {
            case 0:
                C8541r.m11034b(obj);
                AbstractC9281C<Object> abstractC9281C2 = this.f33168b;
                if (!(abstractC9281C2 instanceof AbstractC9281C.d)) {
                    c9305z = this;
                    boolean z11 = abstractC9281C2 instanceof AbstractC9281C.b;
                    if (!z11) {
                        if (z11) {
                            if (abstractC9281C2 instanceof AbstractC9281C.a) {
                                if (((Boolean) c9305z.f33169c.f33163j.getValue()).booleanValue()) {
                                    AbstractC9304Y<Object> abstractC9304Y2 = c9305z.f33169c;
                                    abstractC9304Y2.f33157d.m13157e(c9305z.f33168b);
                                    c9305z.f33167a = 6;
                                } else {
                                    c9305z.f33167a = 5;
                                    if (C19754V.m26293f(c9305z) != enumC18475a) {
                                        AbstractC9304Y<Object> abstractC9304Y3 = c9305z.f33169c;
                                        abstractC9304Y3.f33157d.m13157e(c9305z.f33168b);
                                        c9305z.f33167a = 6;
                                    }
                                }
                            } else if (abstractC9281C2 instanceof AbstractC9281C.c) {
                                AbstractC9281C.c cVar = (AbstractC9281C.c) abstractC9281C2;
                                c9305z.f33169c.f33158e.m13119d(cVar.f32958a, cVar.f32959b);
                            }
                            break;
                        } else {
                            if (((Boolean) c9305z.f33169c.f33163j.getValue()).booleanValue()) {
                                AbstractC9304Y<Object> abstractC9304Y4 = c9305z.f33169c;
                                abstractC9304Y4.f33157d.m13157e(c9305z.f33168b);
                                c9305z.f33167a = 4;
                            } else {
                                c9305z.f33167a = 3;
                                if (C19754V.m26293f(c9305z) != enumC18475a) {
                                    AbstractC9304Y<Object> abstractC9304Y5 = c9305z.f33169c;
                                    abstractC9304Y5.f33157d.m13157e(c9305z.f33168b);
                                    c9305z.f33167a = 4;
                                }
                            }
                            break;
                        }
                        return enumC18475a;
                    }
                    AbstractC9281C.b bVar2 = (AbstractC9281C.b) abstractC9281C2;
                    if (bVar2.f32952a == EnumC6285D.REFRESH) {
                        AbstractC9304Y<Object> abstractC9304Y6 = c9305z.f33169c;
                        List<C9333n0<T>> list = bVar2.f32953b;
                        int i10 = bVar2.f32954c;
                        int i11 = bVar2.f32955d;
                        C9346y c9346y = bVar2.f32956e;
                        C9346y c9346y2 = bVar2.f32957f;
                        C9284F.b bVar3 = c9305z.f33170d.f33136c;
                        c9305z.f33167a = 2;
                        break;
                    }
                    if (z11) {
                        if (abstractC9281C2 instanceof AbstractC9281C.a) {
                            if (((Boolean) c9305z.f33169c.f33163j.getValue()).booleanValue()) {
                                AbstractC9304Y<Object> abstractC9304Y7 = c9305z.f33169c;
                                abstractC9304Y7.f33157d.m13157e(c9305z.f33168b);
                                c9305z.f33167a = 6;
                            } else {
                                c9305z.f33167a = 5;
                                if (C19754V.m26293f(c9305z) != enumC18475a) {
                                    AbstractC9304Y<Object> abstractC9304Y8 = c9305z.f33169c;
                                    abstractC9304Y8.f33157d.m13157e(c9305z.f33168b);
                                    c9305z.f33167a = 6;
                                }
                            }
                        } else if (abstractC9281C2 instanceof AbstractC9281C.c) {
                            AbstractC9281C.c cVar2 = (AbstractC9281C.c) abstractC9281C2;
                            c9305z.f33169c.f33158e.m13119d(cVar2.f32958a, cVar2.f32959b);
                        }
                        break;
                    } else {
                        if (((Boolean) c9305z.f33169c.f33163j.getValue()).booleanValue()) {
                            AbstractC9304Y<Object> abstractC9304Y9 = c9305z.f33169c;
                            abstractC9304Y9.f33157d.m13157e(c9305z.f33168b);
                            c9305z.f33167a = 4;
                        } else {
                            c9305z.f33167a = 3;
                            if (C19754V.m26293f(c9305z) != enumC18475a) {
                                AbstractC9304Y<Object> abstractC9304Y10 = c9305z.f33169c;
                                abstractC9304Y10.f33157d.m13157e(c9305z.f33168b);
                                c9305z.f33167a = 4;
                            }
                        }
                        break;
                    }
                    return enumC18475a;
                    abstractC9281C = c9305z.f33168b;
                    if ((abstractC9281C instanceof AbstractC9281C.b) || (abstractC9281C instanceof AbstractC9281C.a) || (abstractC9281C instanceof AbstractC9281C.d)) {
                        it = c9305z.f33169c.f33159f.iterator();
                        while (it.hasNext()) {
                            it.next().invoke();
                        }
                    }
                    return Unit.f64582a;
                }
                AbstractC9304Y<Object> abstractC9304Y11 = this.f33169c;
                List listM568l = C0354c.m568l(new C9333n0(0, ((AbstractC9281C.d) this.f33168b).f32960a));
                AbstractC9281C.d dVar = (AbstractC9281C.d) this.f33168b;
                dVar.getClass();
                dVar.getClass();
                dVar.getClass();
                dVar.getClass();
                C9284F.b bVar4 = this.f33170d.f33136c;
                this.f33167a = 1;
                c9305z = this;
                break;
                break;
            case 1:
            case 2:
                C8541r.m11034b(obj);
                c9305z = this;
                abstractC9281C = c9305z.f33168b;
                if (abstractC9281C instanceof AbstractC9281C.b) {
                    it = c9305z.f33169c.f33159f.iterator();
                    while (it.hasNext()) {
                        it.next().invoke();
                    }
                } else {
                    it = c9305z.f33169c.f33159f.iterator();
                    while (it.hasNext()) {
                        it.next().invoke();
                    }
                }
                return Unit.f64582a;
            case 3:
                C8541r.m11034b(obj);
                c9305z = this;
                AbstractC9304Y<Object> abstractC9304Y12 = c9305z.f33169c;
                abstractC9304Y12.f33157d.m13157e(c9305z.f33168b);
                c9305z.f33167a = 4;
                break;
            case 4:
                C8541r.m11034b(obj);
                c9305z = this;
                C9279A c9279a = c9305z.f33169c.f33158e;
                AbstractC9281C.b bVar5 = (AbstractC9281C.b) c9305z.f33168b;
                c9279a.m13119d(bVar5.f32956e, bVar5.f32957f);
                C6333n c6333n = (C6333n) c9305z.f33169c.f33158e.f32938c.f16334a.getValue();
                C9346y c9346y3 = c6333n != null ? c6333n.f21291d : null;
                if (c9346y3 == null) {
                    throw new IllegalStateException("PagingDataPresenter.combinedLoadStatesCollection.stateFlow should not hold null CombinedLoadStates after Insert event.");
                }
                boolean z12 = c9346y3.f33380b.f33374a;
                boolean z13 = c9346y3.f33381c.f33374a;
                AbstractC9281C.b bVar6 = (AbstractC9281C.b) c9305z.f33168b;
                EnumC6285D enumC6285D = bVar6.f32952a;
                boolean z14 = ((enumC6285D == EnumC6285D.PREPEND && z12) || (enumC6285D == EnumC6285D.APPEND && z13)) ? false : true;
                Iterable iterable = bVar6.f32953b;
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it2 = iterable.iterator();
                    while (it2.hasNext()) {
                        if (!((C9333n0) it2.next()).f33327b.isEmpty()) {
                            z10 = false;
                        }
                    }
                }
                if (!z14) {
                    c9305z.f33169c.f33161h = false;
                } else if (c9305z.f33169c.f33161h || z10) {
                    if (z10) {
                        abstractC9304Y = c9305z.f33169c;
                        bVar = abstractC9304Y.f33155b;
                        if (bVar != null) {
                            bVar.m13127a(abstractC9304Y.f33157d.m13154a(abstractC9304Y.f33162i));
                        }
                    } else {
                        int i12 = c9305z.f33169c.f33162i;
                        AbstractC9304Y<Object> abstractC9304Y13 = c9305z.f33169c;
                        if (i12 >= abstractC9304Y13.f33157d.f33097c) {
                            int i13 = abstractC9304Y13.f33162i;
                            AbstractC9304Y<Object> abstractC9304Y14 = c9305z.f33169c;
                            C9298S<Object> c9298s = abstractC9304Y14.f33157d;
                            if (i13 > c9298s.f33097c + c9298s.f33096b) {
                                abstractC9304Y = c9305z.f33169c;
                                bVar = abstractC9304Y.f33155b;
                                if (bVar != null) {
                                    bVar.m13127a(abstractC9304Y.f33157d.m13154a(abstractC9304Y.f33162i));
                                }
                            } else {
                                abstractC9304Y14.f33161h = false;
                            }
                        } else {
                            abstractC9304Y = c9305z.f33169c;
                            bVar = abstractC9304Y.f33155b;
                            if (bVar != null) {
                                bVar.m13127a(abstractC9304Y.f33157d.m13154a(abstractC9304Y.f33162i));
                            }
                        }
                    }
                }
                abstractC9281C = c9305z.f33168b;
                if (abstractC9281C instanceof AbstractC9281C.b) {
                    it = c9305z.f33169c.f33159f.iterator();
                    while (it.hasNext()) {
                        it.next().invoke();
                    }
                } else {
                    it = c9305z.f33169c.f33159f.iterator();
                    while (it.hasNext()) {
                        it.next().invoke();
                    }
                }
                return Unit.f64582a;
            case 5:
                C8541r.m11034b(obj);
                c9305z = this;
                AbstractC9304Y<Object> abstractC9304Y15 = c9305z.f33169c;
                abstractC9304Y15.f33157d.m13157e(c9305z.f33168b);
                c9305z.f33167a = 6;
                break;
            case 6:
                C8541r.m11034b(obj);
                c9305z = this;
                C9279A c9279a2 = c9305z.f33169c.f33158e;
                EnumC6285D type = ((AbstractC9281C.a) c9305z.f33168b).f32946a;
                c9279a2.getClass();
                C19981l.m26525g(type, "type");
                c9279a2.m13118c(new C1839x(type, 1, c9279a2));
                c9305z.f33169c.f33161h = false;
                abstractC9281C = c9305z.f33168b;
                if (abstractC9281C instanceof AbstractC9281C.b) {
                    it = c9305z.f33169c.f33159f.iterator();
                    while (it.hasNext()) {
                        it.next().invoke();
                    }
                } else {
                    it = c9305z.f33169c.f33159f.iterator();
                    while (it.hasNext()) {
                        it.next().invoke();
                    }
                }
                return Unit.f64582a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
