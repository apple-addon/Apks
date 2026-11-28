package p312p1;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: p1.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5660h implements InterfaceC5658g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AccessibilityManager f67918a;

    public C5660h(Context context) {
        Object systemService = context.getSystemService("accessibility");
        l.e(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.f67918a = (AccessibilityManager) systemService;
    }

    @Override // p312p1.InterfaceC5658g
    public final long a(long j10, boolean z10) {
        if (j10 >= 2147483647L) {
            return j10;
        }
        int recommendedTimeoutMillis = this.f67918a.getRecommendedTimeoutMillis((int) j10, z10 ? 7 : 3);
        if (recommendedTimeoutMillis == Integer.MAX_VALUE) {
            return Long.MAX_VALUE;
        }
        return recommendedTimeoutMillis;
    }
}
