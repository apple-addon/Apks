package p031b7;

import com.apple.android.music.playback.BR;
import kotlin.coroutines.Continuation;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.RadioMediaProvider", f = "RadioMediaProvider.kt", l = {BR.hideDescription}, m = "createRadioQueueProvider")
public final class K extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f35158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String[] f35159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f35160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f35161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Y f35162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f35163f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(Y y10, Continuation<? super K> continuation) {
        super(continuation);
        this.f35162e = y10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35161d = obj;
        this.f35163f |= Integer.MIN_VALUE;
        return this.f35162e.c(null, null, this);
    }
}
