package Ye;

import android.view.View;
import java.util.WeakHashMap;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f26970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f26971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f26972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f26973d;

    public g(View view) {
        this.f26970a = view;
    }

    public final void a() {
        int i10 = this.f26973d;
        View view = this.f26970a;
        int top = i10 - (view.getTop() - this.f26971b);
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        view.offsetTopAndBottom(top);
        view.offsetLeftAndRight(0 - (view.getLeft() - this.f26972c));
    }

    public final boolean b(int i10) {
        if (this.f26973d == i10) {
            return false;
        }
        this.f26973d = i10;
        a();
        return true;
    }
}
