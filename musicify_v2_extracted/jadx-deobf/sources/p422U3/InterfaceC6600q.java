package p422U3;

import java.util.List;
import p047C3.C0550x;
import p381S3.AbstractC5728b;
import p381S3.AbstractC5730d;
import p381S3.InterfaceC5731e;
import p987z3.C25713N;
import p987z3.C25739r;

/* JADX INFO: renamed from: U3.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC6600q extends InterfaceC6604u {

    /* JADX INFO: renamed from: U3.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C25713N f22323a;

        /* JADX INFO: renamed from: b */
        public final int[] f22324b;

        public a(C25713N c25713n, int[] iArr) {
            if (iArr.length == 0) {
                C0550x.m1060e("Empty tracks are not allowed", new IllegalArgumentException());
            }
            this.f22323a = c25713n;
            this.f22324b = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo8920a(int i10, long j10);

    /* JADX INFO: renamed from: b */
    void mo5345b(long j10, long j11, long j12, List<? extends AbstractC5730d> list, InterfaceC5731e[] interfaceC5731eArr);

    /* JADX INFO: renamed from: c */
    boolean mo8921c(int i10, long j10);

    /* JADX INFO: renamed from: d */
    default boolean mo8954d(long j10, AbstractC5728b abstractC5728b, List<? extends AbstractC5730d> list) {
        return false;
    }

    void disable();

    void enable();

    int evaluateQueueSize(long j10, List<? extends AbstractC5730d> list);

    C25739r getSelectedFormat();

    int getSelectedIndex();

    int getSelectedIndexInTrackGroup();

    Object getSelectionData();

    int getSelectionReason();

    void onPlaybackSpeed(float f10);

    /* JADX INFO: renamed from: f */
    default void mo8955f() {
    }

    default void onDiscontinuity() {
    }

    /* JADX INFO: renamed from: e */
    default void mo8922e(boolean z10) {
    }
}
