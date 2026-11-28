package p202ja;

import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.PreferencesManagerBridge$getString$1", f = "PreferencesManagerBridge.kt", l = {BR.hasProfile}, m = "invokeSuspend")
public final class G0 extends i implements l<Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O2.e.a<String> f60470b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G0(O2.e.a aVar, Continuation continuation) {
        super(1, continuation);
        this.f60470b = aVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new G0(this.f60470b, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super String> continuation) {
        return ((G0) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f60469a;
        if (i10 == 0) {
            r.b(obj);
            I0.f60480a.getClass();
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            E0 e0E = AppleMusicApplication.a.c().e();
            this.f60469a = 1;
            obj = e0E.f(this.f60470b, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        String str = (String) obj;
        if (str == null) {
            return null;
        }
        return str;
    }
}
