package p010a8;

import com.apple.android.music.AppleMusicApplication;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f28848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f28849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f28850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f28851d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f28852e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f28853f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f28854g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(int i10, int i11) {
        this(i10, AppleMusicApplication.a.a().getText(i11).toString());
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(int i10, int i11, int i12) {
        this(i10, AppleMusicApplication.a.a().getText(i11).toString());
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        this.f28854g = true;
    }

    public a(int i10, String str) {
        this.f28854g = false;
        this.f28852e = i10;
        this.f28849b = str;
    }
}
