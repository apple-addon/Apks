package p808p1;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: p1.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21449h implements InterfaceC21446g {

    /* JADX INFO: renamed from: a */
    public final AccessibilityManager f69603a;

    public C21449h(Context context) {
        Object systemService = context.getSystemService("accessibility");
        C19981l.m26523e(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.f69603a = (AccessibilityManager) systemService;
    }

    @Override // p808p1.InterfaceC21446g
    /* JADX INFO: renamed from: a */
    public final long mo28186a(long j10, boolean z10) {
        if (j10 >= 2147483647L) {
            return j10;
        }
        int recommendedTimeoutMillis = this.f69603a.getRecommendedTimeoutMillis((int) j10, z10 ? 7 : 3);
        if (recommendedTimeoutMillis == Integer.MAX_VALUE) {
            return Long.MAX_VALUE;
        }
        return recommendedTimeoutMillis;
    }
}
