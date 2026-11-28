package p520Z2;

import ai.C8537n;
import android.os.Build;
import android.widget.RemoteViews;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p759m3.AbstractC20570b;

/* JADX INFO: renamed from: Z2.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8161v {
    /* JADX INFO: renamed from: a */
    public static void m10680a(RemoteViews remoteViews, int i10, AbstractC20570b abstractC20570b) {
        C19981l.m26525g(remoteViews, "<this>");
        if (Build.VERSION.SDK_INT < 31) {
            throw new IllegalArgumentException("setClipToOutline is only available on SDK 31 and higher".toString());
        }
        remoteViews.setBoolean(i10, "setClipToOutline", true);
        if (abstractC20570b instanceof AbstractC20570b.a) {
            remoteViews.setViewOutlinePreferredRadius(i10, ((AbstractC20570b.a) abstractC20570b).f66729a, 1);
        } else if (abstractC20570b instanceof AbstractC20570b.d) {
            ((AbstractC20570b.d) abstractC20570b).getClass();
            remoteViews.setViewOutlinePreferredRadiusDimen(i10, 0);
        } else {
            throw new IllegalStateException(("Rounded corners should not be " + abstractC20570b.getClass().getCanonicalName()).toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m10681b(RemoteViews remoteViews, int i10, AbstractC20570b abstractC20570b) {
        if (abstractC20570b instanceof AbstractC20570b.e) {
            remoteViews.setViewLayoutHeight(i10, -2.0f, 0);
        } else if (abstractC20570b instanceof AbstractC20570b.b) {
            remoteViews.setViewLayoutHeight(i10, 0.0f, 0);
        } else if (abstractC20570b instanceof AbstractC20570b.a) {
            remoteViews.setViewLayoutHeight(i10, ((AbstractC20570b.a) abstractC20570b).f66729a, 1);
        } else if (abstractC20570b instanceof AbstractC20570b.d) {
            ((AbstractC20570b.d) abstractC20570b).getClass();
            remoteViews.setViewLayoutHeightDimen(i10, 0);
        } else {
            if (!C19981l.m26521c(abstractC20570b, AbstractC20570b.c.f66731a)) {
                throw new C8537n();
            }
            remoteViews.setViewLayoutHeight(i10, -1.0f, 0);
        }
        Unit unit = Unit.f64582a;
    }

    /* JADX INFO: renamed from: c */
    public static void m10682c(RemoteViews remoteViews, int i10, AbstractC20570b abstractC20570b) {
        if (abstractC20570b instanceof AbstractC20570b.e) {
            remoteViews.setViewLayoutWidth(i10, -2.0f, 0);
        } else if (abstractC20570b instanceof AbstractC20570b.b) {
            remoteViews.setViewLayoutWidth(i10, 0.0f, 0);
        } else if (abstractC20570b instanceof AbstractC20570b.a) {
            remoteViews.setViewLayoutWidth(i10, ((AbstractC20570b.a) abstractC20570b).f66729a, 1);
        } else if (abstractC20570b instanceof AbstractC20570b.d) {
            ((AbstractC20570b.d) abstractC20570b).getClass();
            remoteViews.setViewLayoutWidthDimen(i10, 0);
        } else {
            if (!C19981l.m26521c(abstractC20570b, AbstractC20570b.c.f66731a)) {
                throw new C8537n();
            }
            remoteViews.setViewLayoutWidth(i10, -1.0f, 0);
        }
        Unit unit = Unit.f64582a;
    }
}
