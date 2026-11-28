package Rb;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.UtilsKt$systemMotionEnabledFlow$1", f = "Utils.kt", l = {BR.isTitleVisible}, m = "invokeSuspend")
public final class G extends p150gi.i implements p308oi.p<Pj.t<? super Boolean>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f16982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f16983c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Pj.t<Boolean> f16984a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Context f16985b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Pj.t<? super Boolean> tVar, Context context, Handler handler) {
            super(handler);
            this.f16984a = tVar;
            this.f16985b = context;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z10) {
            Context context = this.f16985b;
            kotlin.jvm.internal.l.d(context);
            this.f16984a.e(Boolean.valueOf(I.b(context)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(Context context, Continuation<? super G> continuation) {
        super(2, continuation);
        this.f16983c = context;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        G g10 = new G(this.f16983c, continuation);
        g10.f16982b = obj;
        return g10;
    }

    @Override // p308oi.p
    public final Object invoke(Pj.t<? super Boolean> tVar, Continuation<? super Unit> continuation) {
        return ((G) create(tVar, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f16981a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Pj.t tVar = (Pj.t) this.f16982b;
            Handler handler = new Handler(Looper.getMainLooper());
            Context context = this.f16983c;
            a aVar2 = new a(tVar, context, handler);
            ContentResolver contentResolver = context.getContentResolver();
            contentResolver.registerContentObserver(Settings.Global.getUriFor("transition_animation_scale"), false, aVar2);
            contentResolver.registerContentObserver(Settings.Global.getUriFor("window_animation_scale"), false, aVar2);
            F f10 = new F(contentResolver, 0, aVar2);
            this.f16981a = 1;
            if (Pj.r.a(tVar, f10, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
