package p449w3;

import K4.E;
import android.media.VolumeProvider;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f80205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f80206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f80207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f80208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public E f80209e;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static void a(VolumeProvider volumeProvider, int i10) {
            volumeProvider.setCurrentVolume(i10);
        }
    }

    public d(int i10, int i11, String str, int i12) {
        this.f80205a = i10;
        this.f80206b = i11;
        this.f80208d = i12;
        this.f80207c = str;
    }
}
