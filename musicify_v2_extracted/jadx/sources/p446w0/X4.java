package p446w0;

import Zj.a;
import com.apple.android.music.playback.BR;
import kotlin.coroutines.Continuation;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material3.SnackbarHostState", f = "SnackbarHost.kt", l = {BR.symbolImageRes, BR.textColor}, m = "showSnackbar")
public final class X4 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC6441k5 f78765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f78766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f78767c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ W4 f78768d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f78769e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X4(W4 w10, Continuation<? super X4> continuation) {
        super(continuation);
        this.f78768d = w10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f78767c = obj;
        this.f78769e |= Integer.MIN_VALUE;
        return this.f78768d.a(null, this);
    }
}
