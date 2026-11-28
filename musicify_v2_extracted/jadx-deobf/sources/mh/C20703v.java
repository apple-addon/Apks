package mh;

import ai.C8531h;
import ai.C8541r;
import androidx.lifecycle.AbstractC9187u;
import com.apple.android.music.library3.C12947Q0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p355Qj.C4875l0;
import p355Qj.InterfaceC4866h;
import p438V0.InterfaceC6963I;
import p498Y0.C7880e;
import p609e.ActivityC18198i;
import p786o1.C21004i;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;

/* JADX INFO: renamed from: mh.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "dev.chrisbanes.haze.HazeSourceNode_androidKt$clearHazeAreaLayerOnStop$1", m24904f = "HazeSourceNode.android.kt", m24905l = {18}, m24906m = "invokeSuspend")
public final class C20703v extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f67262a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ActivityC18198i f67263b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C20702u f67264c;

    /* JADX INFO: renamed from: mh.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C20702u f67265a;

        public a(C20702u c20702u) {
            this.f67265a = c20702u;
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            if (((AbstractC9187u.b) obj).compareTo(AbstractC9187u.b.CREATED) <= 0) {
                C20702u c20702u = this.f67265a;
                C20688g c20688g = c20702u.f67258L;
                C19981l.m26525g(c20688g, "<this>");
                C7880e c7880eM27237a = c20688g.m27237a();
                if (c7880eM27237a != null) {
                    ((InterfaceC6963I) C21004i.m27763a(c20702u, C21471o0.f69650g)).mo8264a(c7880eM27237a);
                }
                c20688g.f67215f.setValue(null);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20703v(ActivityC18198i activityC18198i, C20702u c20702u, Continuation<? super C20703v> continuation) {
        super(2, continuation);
        this.f67263b = activityC18198i;
        this.f67264c = c20702u;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C20703v(this.f67263b, this.f67264c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C20703v) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f67262a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C4875l0 c4875l0M16676f = C12947Q0.m16676f(this.f67263b.f63366a.f31902j);
            a aVar = new a(this.f67264c);
            this.f67262a = 1;
            if (c4875l0M16676f.f16334a.collect(aVar, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        throw new C8531h();
    }
}
