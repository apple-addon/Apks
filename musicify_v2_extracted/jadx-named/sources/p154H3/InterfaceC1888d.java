package p154H3;

import p154H3.C1889e;
import p924w4.C24306l;

/* JADX INFO: renamed from: H3.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1888d<I, O, E extends C1889e> {
    /* JADX INFO: renamed from: a */
    void mo3178a(long j10);

    /* JADX INFO: renamed from: b */
    void mo3179b(C24306l c24306l) throws C1889e;

    I dequeueInputBuffer() throws C1889e;

    O dequeueOutputBuffer() throws C1889e;

    void flush();

    void release();
}
