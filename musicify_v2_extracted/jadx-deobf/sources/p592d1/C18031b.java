package p592d1;

import android.os.Build;
import android.view.View;
import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import java.util.WeakHashMap;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: d1.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18031b implements InterfaceC18030a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f58007a;

    /* JADX INFO: renamed from: b */
    public final View f58008b;

    public /* synthetic */ C18031b(View view, int i10) {
        this.f58007a = i10;
        this.f58008b = view;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x006d  */
    /* JADX WARN: Code duplicated, block: B:81:0x00c1  */
    @Override // p592d1.InterfaceC18030a
    /* JADX INFO: renamed from: a */
    public final void mo24018a(int i10) {
        View view = this.f58008b;
        int i11 = 1;
        int i12 = 6;
        switch (this.f58007a) {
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
                ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = (ViewTreeObserverOnGlobalLayoutListenerC8824a) view;
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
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
                    viewTreeObserverOnGlobalLayoutListenerC8824a.performHapticFeedback(i12);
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
                WeakHashMap<View, C24873Q> weakHashMap2 = C24861E.f84630a;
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
