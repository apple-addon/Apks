package K2;

import com.apple.android.music.playback.BR;
import java.io.FileInputStream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.FileReadScope", f = "FileStorage.kt", l = {BR.hideDivider, BR.highlighted}, m = "readData$suspendImpl")
public final class L<T> extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f9929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public FileInputStream f9930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f9931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ M<T> f9932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9933e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(M m10, p150gi.c cVar) {
        super(cVar);
        this.f9932d = m10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f9931c = obj;
        this.f9933e |= Integer.MIN_VALUE;
        return M.f(this.f9932d, this);
    }
}
