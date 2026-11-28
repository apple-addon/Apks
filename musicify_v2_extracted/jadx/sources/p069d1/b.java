package p069d1;

import android.os.Build;
import android.view.View;
import androidx.compose.ui.platform.a;
import java.util.WeakHashMap;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f56511b;

    public /* synthetic */ b(View view, int i10) {
        this.f56510a = i10;
        this.f56511b = view;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x006d  */
    /* JADX WARN: Code duplicated, block: B:81:0x00c1  */
    @Override // p069d1.a
    public final void a(int i10) {
        View view = this.f56511b;
        int i11 = 1;
        int i12 = 6;
        switch (this.f56510a) {
            case 0:
                if (i10 == 16) {
                    i11 = 16;
                } else if (i10 == 6) {
                    i11 = 6;
                } else if (i10 == 13) {
                    i11 = 13;
                } else if (i10 == 23) {
                    i11 = 23;
                } else if (i10 == 3) {
                    i11 = 3;
                } else if (i10 == 0) {
                    i11 = 0;
                } else if (i10 == 17) {
                    i11 = 17;
                } else if (i10 == 27) {
                    i11 = 27;
                } else if (i10 == 26) {
                    i11 = 26;
                } else if (i10 == 9) {
                    i11 = 9;
                } else if (i10 == 22) {
                    i11 = 22;
                } else if (i10 == 21) {
                    i11 = 21;
                } else if (i10 != 1) {
                    i11 = -1;
                }
                a aVar = (a) view;
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                if (i11 == -1) {
                    i12 = -1;
                } else if (Build.VERSION.SDK_INT < 34) {
                    switch (i11) {
                        case 21:
                        case 23:
                        case 26:
                            break;
                        case 22:
                        case 24:
                        case 27:
                            i12 = 4;
                            break;
                        case 25:
                            i12 = 0;
                            break;
                        default:
                            i12 = i11;
                            break;
                    }
                } else {
                    i12 = i11;
                }
                if (i12 != -1) {
                    aVar.performHapticFeedback(i12);
                    break;
                }
                break;
            default:
                if (i10 == 16) {
                    i11 = 16;
                } else if (i10 == 6) {
                    i11 = 6;
                } else if (i10 == 13) {
                    i11 = 13;
                } else if (i10 == 23) {
                    i11 = 23;
                } else if (i10 == 3) {
                    i11 = 3;
                } else if (i10 == 0) {
                    i11 = 0;
                } else if (i10 == 17) {
                    i11 = 17;
                } else if (i10 == 27) {
                    i11 = 27;
                } else if (i10 == 26) {
                    i11 = 26;
                } else if (i10 == 9) {
                    i11 = 9;
                } else if (i10 == 22) {
                    i11 = 22;
                } else if (i10 == 21) {
                    i11 = 21;
                } else if (i10 != 1) {
                    i11 = -1;
                }
                WeakHashMap<View, Q> weakHashMap2 = E.f82782a;
                if (i11 == -1) {
                    i12 = -1;
                } else if (Build.VERSION.SDK_INT < 34) {
                    switch (i11) {
                        case 21:
                        case 23:
                        case 26:
                            break;
                        case 22:
                        case 24:
                        case 27:
                            i12 = 4;
                            break;
                        case 25:
                            i12 = 0;
                            break;
                        default:
                            i12 = i11;
                            break;
                    }
                } else {
                    i12 = i11;
                }
                if (i12 != -1) {
                    view.performHapticFeedback(i12);
                    break;
                }
                break;
        }
    }
}
