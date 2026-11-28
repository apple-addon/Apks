package Z2;

import android.os.Build;
import android.widget.RemoteViews;
import kotlin.Unit;

/* JADX INFO: renamed from: Z2.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2783v {
    public static void a(RemoteViews remoteViews, int i10, p254m3.b bVar) {
        kotlin.jvm.internal.l.g(remoteViews, "<this>");
        if (Build.VERSION.SDK_INT < 31) {
            throw new IllegalArgumentException("setClipToOutline is only available on SDK 31 and higher".toString());
        }
        remoteViews.setBoolean(i10, "setClipToOutline", true);
        if (bVar instanceof m3.b.a) {
            remoteViews.setViewOutlinePreferredRadius(i10, ((m3.b.a) bVar).f65078a, 1);
        } else if (bVar instanceof m3.b.d) {
            ((m3.b.d) bVar).getClass();
            remoteViews.setViewOutlinePreferredRadiusDimen(i10, 0);
        } else {
            throw new IllegalStateException(("Rounded corners should not be " + bVar.getClass().getCanonicalName()).toString());
        }
    }

    public static void b(RemoteViews remoteViews, int i10, p254m3.b bVar) {
        if (bVar instanceof m3.b.e) {
            remoteViews.setViewLayoutHeight(i10, -2.0f, 0);
        } else if (bVar instanceof p254m3.b.C0770b) {
            remoteViews.setViewLayoutHeight(i10, 0.0f, 0);
        } else if (bVar instanceof m3.b.a) {
            remoteViews.setViewLayoutHeight(i10, ((m3.b.a) bVar).f65078a, 1);
        } else if (bVar instanceof m3.b.d) {
            ((m3.b.d) bVar).getClass();
            remoteViews.setViewLayoutHeightDimen(i10, 0);
        } else {
            if (!kotlin.jvm.internal.l.c(bVar, m3.b.c.f65080a)) {
                throw new p020ai.n();
            }
            remoteViews.setViewLayoutHeight(i10, -1.0f, 0);
        }
        Unit unit = Unit.f62964a;
    }

    public static void c(RemoteViews remoteViews, int i10, p254m3.b bVar) {
        if (bVar instanceof m3.b.e) {
            remoteViews.setViewLayoutWidth(i10, -2.0f, 0);
        } else if (bVar instanceof p254m3.b.C0770b) {
            remoteViews.setViewLayoutWidth(i10, 0.0f, 0);
        } else if (bVar instanceof m3.b.a) {
            remoteViews.setViewLayoutWidth(i10, ((m3.b.a) bVar).f65078a, 1);
        } else if (bVar instanceof m3.b.d) {
            ((m3.b.d) bVar).getClass();
            remoteViews.setViewLayoutWidthDimen(i10, 0);
        } else {
            if (!kotlin.jvm.internal.l.c(bVar, m3.b.c.f65080a)) {
                throw new p020ai.n();
            }
            remoteViews.setViewLayoutWidth(i10, -1.0f, 0);
        }
        Unit unit = Unit.f62964a;
    }
}
