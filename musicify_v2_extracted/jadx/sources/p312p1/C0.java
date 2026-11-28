package p312p1;

import android.content.Context;
import android.view.GestureDetector;
import androidx.compose.ui.platform.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a.i f67779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f67780b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f67781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final GestureDetector f67782d;

    public C0(Context context, a.i iVar) {
        this.f67779a = iVar;
        this.f67782d = new GestureDetector(context, new B0(this));
    }
}
