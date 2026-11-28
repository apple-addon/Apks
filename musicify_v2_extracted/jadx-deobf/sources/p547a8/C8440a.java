package p547a8;

import com.apple.android.music.AppleMusicApplication;
import java.util.ArrayList;

/* JADX INFO: renamed from: a8.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C8440a {

    /* JADX INFO: renamed from: a */
    public boolean f29258a;

    /* JADX INFO: renamed from: b */
    public final String f29259b;

    /* JADX INFO: renamed from: c */
    public ArrayList f29260c;

    /* JADX INFO: renamed from: d */
    public int f29261d;

    /* JADX INFO: renamed from: e */
    public final int f29262e;

    /* JADX INFO: renamed from: f */
    public boolean f29263f;

    /* JADX INFO: renamed from: g */
    public boolean f29264g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C8440a(int i10, int i11) {
        this(i10, AppleMusicApplication.C10541a.m15193a().getText(i11).toString());
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C8440a(int i10, int i11, int i12) {
        this(i10, AppleMusicApplication.C10541a.m15193a().getText(i11).toString());
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        this.f29264g = true;
    }

    public C8440a(int i10, String str) {
        this.f29264g = false;
        this.f29262e = i10;
        this.f29259b = str;
    }
}
