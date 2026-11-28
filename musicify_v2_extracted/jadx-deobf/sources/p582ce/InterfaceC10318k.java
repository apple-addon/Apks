package p582ce;

import p582ce.AbstractC10316i;

/* JADX INFO: renamed from: ce.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC10318k<T extends AbstractC10316i> {
    void onSessionEnded(T t9, int i10);

    void onSessionEnding(T t9);

    void onSessionResumeFailed(T t9, int i10);

    void onSessionResumed(T t9, boolean z10);

    void onSessionResuming(T t9, String str);

    void onSessionStartFailed(T t9, int i10);

    void onSessionStarted(T t9, String str);

    void onSessionStarting(T t9);

    void onSessionSuspended(T t9, int i10);
}
