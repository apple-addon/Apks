package com.apple.android.medialibrary.results;

/* JADX INFO: renamed from: com.apple.android.medialibrary.results.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10521h {

    /* JADX INFO: renamed from: a */
    public final a f38417a;

    /* JADX INFO: renamed from: com.apple.android.medialibrary.results.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public enum a {
        NoReason(0),
        InitialLoadItemsFailed(1),
        InitialLoadContainersFailed(2),
        InitialLoadLyricsFailed(3),
        InitialLoadLikesFailed(4),
        ValidationFailed(5),
        ResourcesFailed(6);

        int failedReason;

        a(int i10) {
            this.failedReason = i10;
        }

        /* JADX INFO: renamed from: a */
        public static a m15157a(int i10) {
            for (a aVar : values()) {
                if (aVar.failedReason == i10) {
                    return aVar;
                }
            }
            return NoReason;
        }
    }

    public C10521h(a aVar) {
        this.f38417a = aVar;
    }
}
