package p312p1;

import Pj.c;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B1 extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f67777a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B1(c cVar, Handler handler) {
        super(handler);
        this.f67777a = cVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z10, Uri uri) {
        this.f67777a.e(Unit.f62964a);
    }
}
