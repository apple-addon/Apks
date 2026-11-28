package p304Oa;

import ai.C8541r;
import android.content.Context;
import android.widget.Toast;
import com.apple.mediaservices.amsfacade.AmsApi;
import com.apple.mediaservices.amsfacade.AmsApiKt;
import com.apple.mediaservices.amsfacade.ErrorCode;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4087Y;
import p292Nj.InterfaceC4052G;
import p313Oj.AbstractC4538e;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Oa.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.settings.util.AmsDebugUtils$performHeartBeatAsync$1", m24904f = "AmsDebugUtils.kt", m24905l = {21, 23, 34}, m24906m = "invokeSuspend")
public final class C4424a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f15070a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f15071b;

    /* JADX INFO: renamed from: Oa.a$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings.util.AmsDebugUtils$performHeartBeatAsync$1$1", m24904f = "AmsDebugUtils.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f15072a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ErrorCode f15073b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, ErrorCode errorCode, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f15072a = context;
            this.f15073b = errorCode;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f15072a, this.f15073b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            ErrorCode errorCode = this.f15073b;
            Toast.makeText(this.f15072a, "AMS HeartBeat: " + errorCode.getValue() + " (server=" + errorCode.getServerCode() + ")", 1).show();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Oa.a$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings.util.AmsDebugUtils$performHeartBeatAsync$1$2", m24904f = "AmsDebugUtils.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f15074a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Exception f15075b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, Exception exc, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f15074a = context;
            this.f15075b = exc;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f15074a, this.f15075b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            Toast.makeText(this.f15074a, "AMS HeartBeat failed: " + this.f15075b.getMessage(), 1).show();
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4424a(Context context, Continuation<? super C4424a> continuation) {
        super(2, continuation);
        this.f15071b = context;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4424a(this.f15071b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C4424a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004c, code lost:
    
        if (p292Nj.C4101g.m6224f(r1, r6, r7) == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005e, code lost:
    
        if (p292Nj.C4101g.m6224f(r1, r5, r7) == r0) goto L24;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f15070a;
        Context context = this.f15071b;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                AmsApi amsApi = AmsApiKt.getAmsApi();
                this.f15070a = 1;
                obj = amsApi.performHeartBeat(this);
                if (obj == enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2 && i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
            ErrorCode errorCode = (ErrorCode) obj;
            Objects.toString(errorCode);
            C7858c c7858c = C4087Y.f13770a;
            AbstractC4538e abstractC4538e = C6890q.f23247a;
            a aVar = new a(context, errorCode, null);
            this.f15070a = 2;
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception e11) {
            C7858c c7858c2 = C4087Y.f13770a;
            AbstractC4538e abstractC4538e2 = C6890q.f23247a;
            b bVar = new b(context, e11, null);
            this.f15070a = 3;
        }
    }
}
