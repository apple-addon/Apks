package Ud;

import android.view.View;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f22631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f22632f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f22633g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f22634h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f22635i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f22636j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f22637k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f22638m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f22640o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f22641p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f22642q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f22643r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22627a = Log.LOG_LEVEL_OFF;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22628b = Log.LOG_LEVEL_OFF;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22629c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f22630d = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f22639n = new ArrayList();

    public final int a() {
        return this.f22634h - this.f22635i;
    }

    public final void b(View view, int i10, int i11, int i12, int i13) {
        b bVar = (b) view.getLayoutParams();
        this.f22627a = Math.min(this.f22627a, (view.getLeft() - bVar.T()) - i10);
        this.f22628b = Math.min(this.f22628b, (view.getTop() - bVar.B()) - i11);
        this.f22629c = Math.max(this.f22629c, bVar.W() + view.getRight() + i12);
        this.f22630d = Math.max(this.f22630d, bVar.R() + view.getBottom() + i13);
    }
}
