package com.apple.android.mediaservices.utils;

import com.apple.android.mediaservices.javanative.utils.SVErrorReporter;
import com.apple.android.mediaservices.javanative.utils.SVErrorReporterFactory;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SVErrorReporter.SVErrorReporterPtr f37833a;

    /* JADX INFO: renamed from: com.apple.android.mediaservices.utils.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C0459a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37834a;

        static {
            int[] iArr = new int[b.values().length];
            f37834a = iArr;
            try {
                iArr[b.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37834a[b.CRASHLYTICS_ERROR_REPORTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f37834a[b.CRASHLYTICS_ERROR_REPORTER_NOT_NATIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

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

    public static a a(b bVar) {
        a aVar = new a();
        if (C0459a.f37834a[bVar.ordinal()] != 2) {
            return aVar;
        }
        aVar.f37833a = SVErrorReporterFactory.create(bVar.type);
        return aVar;
    }
}
