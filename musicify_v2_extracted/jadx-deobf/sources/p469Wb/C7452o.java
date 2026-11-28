package p469Wb;

import ai.C8541r;
import bi.C10083v;
import com.apple.android.music.player.C13827j;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4045C0;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p984z0.C25512C0;

/* JADX INFO: renamed from: Wb.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.ui.component.swipeactions.SwipeActionsContainerKt$SwipeActionsContainer$3$1", m24904f = "SwipeActionsContainer.kt", m24905l = {88, 88}, m24906m = "invokeSuspend")
public final class C7452o extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public Throwable f25267a;

    /* JADX INFO: renamed from: b */
    public int f25268b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C7435A f25269c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ List<C7438a> f25270d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ List<C7438a> f25271e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f25272f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C7456s f25273g;

    /* JADX INFO: renamed from: Wb.o$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.ui.component.swipeactions.SwipeActionsContainerKt$SwipeActionsContainer$3$1$1$1", m24904f = "SwipeActionsContainer.kt", m24905l = {90}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f25274a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C7435A f25275b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C7456s f25276c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f25277d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i10, C7456s c7456s, C7435A c7435a, Continuation continuation) {
            super(2, continuation);
            this.f25275b = c7435a;
            this.f25276c = c7456s;
            this.f25277d = i10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f25277d, this.f25276c, this.f25275b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f25274a;
            C7435A c7435a = this.f25275b;
            int i11 = this.f25277d;
            C7456s c7456s = this.f25276c;
            C25512C0 c25512c0 = c7435a.f25188k;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    this.f25274a = 1;
                    if (c7435a.m9887h(this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                c25512c0.setValue(null);
                c7456s.m9892a(i11);
                return Unit.f64582a;
            } catch (Throwable th2) {
                c25512c0.setValue(null);
                c7456s.m9892a(i11);
                throw th2;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7452o(C7435A c7435a, List<C7438a> list, List<C7438a> list2, int i10, C7456s c7456s, Continuation<? super C7452o> continuation) {
        super(2, continuation);
        this.f25269c = c7435a;
        this.f25270d = list;
        this.f25271e = list2;
        this.f25272f = i10;
        this.f25273g = c7456s;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C7452o(this.f25269c, this.f25270d, this.f25271e, this.f25272f, this.f25273g, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C7452o) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0072, code lost:
    
        if (p292Nj.C4101g.m6224f(r1, r2, r9) == r0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0086, code lost:
    
        return r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        C13827j c13827j;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f25268b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C7435A c7435a = this.f25269c;
            EnumC7437C enumC7437C = (EnumC7437C) c7435a.f25188k.getValue();
            if (enumC7437C != null) {
                List<C7438a> startActions = this.f25270d;
                C19981l.m26525g(startActions, "startActions");
                List<C7438a> endActions = this.f25271e;
                C19981l.m26525g(endActions, "endActions");
                EnumC7437C enumC7437C2 = EnumC7437C.Start;
                if (enumC7437C != enumC7437C2) {
                    startActions = endActions;
                }
                enumC7437C.toString();
                int i11 = this.f25272f;
                C7456s c7456s = this.f25273g;
                try {
                    C7438a c7438a = (C7438a) (enumC7437C == enumC7437C2 ? C10083v.m14448d0(startActions) : C10083v.m14457m0(startActions));
                    if (c7438a != null && (c13827j = c7438a.f25196c) != null) {
                        c13827j.invoke();
                    }
                    C4045C0 c4045c0 = C4045C0.f13734a;
                    a aVar = new a(i11, c7456s, c7435a, null);
                    this.f25268b = 1;
                } catch (Throwable th2) {
                    C4045C0 c4045c1 = C4045C0.f13734a;
                    a aVar2 = new a(i11, c7456s, c7435a, null);
                    this.f25267a = th2;
                    this.f25268b = 2;
                    if (C4101g.m6224f(c4045c1, aVar2, this) != enumC18475a) {
                        throw th2;
                    }
                }
            }
        } else {
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Throwable th3 = this.f25267a;
                C8541r.m11034b(obj);
                throw th3;
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
