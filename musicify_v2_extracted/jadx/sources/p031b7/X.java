package p031b7;

import com.apple.android.music.playback.BR;
import java.util.List;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.RadioMediaProvider", f = "RadioMediaProvider.kt", l = {BR.seekable, 401}, m = "provideChildrenForRadioByGenre")
public final class X extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Y f35230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f35231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f35232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f35233d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Y f35234e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f35235f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X(Y y10, c cVar) {
        super(cVar);
        this.f35234e = y10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35233d = obj;
        this.f35235f |= Integer.MIN_VALUE;
        return this.f35234e.o(0, this, null);
    }
}
