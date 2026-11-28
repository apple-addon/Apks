package p060ce;

import android.content.Context;
import p283ne.C5538m;

/* JADX INFO: renamed from: ce.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3212l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f37274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final L f37276c = new L(this);

    public AbstractC3212l(Context context, String str) {
        this.f37274a = context.getApplicationContext();
        C5538m.e(str);
        this.f37275b = str;
    }

    public abstract C3205e a(String str);

    public abstract boolean b();
}
