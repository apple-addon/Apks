package p923w3;

import android.media.VolumeProvider;
import p217K4.C3206E;

/* JADX INFO: renamed from: w3.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC24294d {

    /* JADX INFO: renamed from: a */
    public final int f82032a;

    /* JADX INFO: renamed from: b */
    public final int f82033b;

    /* JADX INFO: renamed from: c */
    public final String f82034c;

    /* JADX INFO: renamed from: d */
    public int f82035d;

    /* JADX INFO: renamed from: e */
    public C3206E f82036e;

    /* JADX INFO: renamed from: w3.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m30514a(VolumeProvider volumeProvider, int i10) {
            volumeProvider.setCurrentVolume(i10);
        }
    }

    public AbstractC24294d(int i10, int i11, String str, int i12) {
        this.f82032a = i10;
        this.f82033b = i11;
        this.f82035d = i12;
        this.f82034c = str;
    }
}
