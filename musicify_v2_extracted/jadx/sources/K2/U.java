package K2;

import com.apple.android.music.playback.BR;
import java.io.FileOutputStream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.FileWriteScope", f = "FileStorage.kt", l = {BR.inviter_email_id}, m = "writeData")
public final class U extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FileOutputStream f9964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public FileOutputStream f9965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f9966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ V<Object> f9967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9968e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U(V v9, p150gi.c cVar) {
        super(cVar);
        this.f9967d = v9;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f9966c = obj;
        this.f9968e |= Integer.MIN_VALUE;
        return this.f9967d.c(null, this);
    }
}
