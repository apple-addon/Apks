package com.apple.android.mediaservices.utils;

import com.apple.android.mediaservices.javanative.utils.SVErrorReporter;
import com.apple.android.mediaservices.javanative.utils.SVErrorReporterFactory;

/* JADX INFO: renamed from: com.apple.android.mediaservices.utils.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10529a {

    /* JADX INFO: renamed from: a */
    public SVErrorReporter.SVErrorReporterPtr f38428a;

    /* JADX INFO: renamed from: com.apple.android.mediaservices.utils.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f38429a;

        static {
            int[] iArr = new int[b.values().length];
            f38429a = iArr;
            try {
                iArr[b.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f38429a[b.CRASHLYTICS_ERROR_REPORTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f38429a[b.CRASHLYTICS_ERROR_REPORTER_NOT_NATIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.mediaservices.utils.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public enum b {
        NONE(0),
        CRASHLYTICS_ERROR_REPORTER(1),
        CRASHLYTICS_ERROR_REPORTER_NOT_NATIVE(2);

        int type;

        b(int i10) {
            this.type = i10;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C10529a m15173a(b bVar) {
        C10529a c10529a = new C10529a();
        if (a.f38429a[bVar.ordinal()] != 2) {
            return c10529a;
        }
        c10529a.f38428a = SVErrorReporterFactory.create(bVar.type);
        return c10529a;
    }
}
