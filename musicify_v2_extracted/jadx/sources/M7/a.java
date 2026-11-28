package M7;

import J4.C1483x;
import J4.r4;
import android.os.Bundle;
import android.view.View;
import com.apple.android.music.common.actionsheet.A;
import com.apple.android.music.common.actionsheet.ActionSheetDialogFragment;
import com.apple.android.music.common.r;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.ArrayList;
import p509z3.C7059w;
import p509z3.y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends r {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final ActionSheetDialogFragment f12313T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final ArrayList f12314U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final CollectionItemView f12315V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final CollectionItemView f12316W;

    /* JADX INFO: renamed from: M7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C0115a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12317a;

        static {
            int[] iArr = new int[A.values().length];
            f12317a = iArr;
            try {
                iArr[A.PLAY_LESS_LIKE_THIS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12317a[A.PLAY_MORE_LIKE_THIS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public a(ActionSheetDialogFragment actionSheetDialogFragment, ArrayList arrayList, CollectionItemView collectionItemView, CollectionItemView collectionItemView2) {
        super(actionSheetDialogFragment.getContext(), null);
        this.f12313T = actionSheetDialogFragment;
        this.f12314U = arrayList;
        this.f12315V = collectionItemView;
        this.f12316W = collectionItemView2;
    }

    public static int w0(C1483x c1483x, int i10) {
        C7059w c7059wC = c1483x.c();
        if (c7059wC != null) {
            y yVar = c7059wC.f86992d;
            Bundle bundle = yVar != null ? yVar.f87167J : null;
            int i11 = bundle != null ? bundle.getInt(MediaSessionConstants.METADATA_KEY_RADIO_LIKE_STATE, 0) : 0;
            if (i10 != 1) {
                if (i10 == 2 && i11 == 0) {
                    return 2;
                }
            } else if (i11 == 0) {
                return 1;
            }
        }
        return 0;
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void z(int i10, View view, CollectionItemView collectionItemView) {
        A a10 = (A) this.f12314U.get(i10);
        C1483x c1483x = p182ia.a.f59746f;
        if (c1483x != null) {
            Bundle bundle = new Bundle(1);
            int i11 = C0115a.f12317a[a10.ordinal()];
            if (i11 == 1) {
                bundle.putInt(MediaSessionConstants.COMMAND_ARGUMENT_RADIO_LIKE_STATE, w0(c1483x, 2));
                c1483x.q0(new r4(MediaSessionConstants.COMMAND_SET_RADIO_LIKE_STATE, Bundle.EMPTY), bundle);
            } else if (i11 == 2) {
                bundle.putInt(MediaSessionConstants.COMMAND_ARGUMENT_RADIO_LIKE_STATE, w0(c1483x, 1));
                c1483x.q0(new r4(MediaSessionConstants.COMMAND_SET_RADIO_LIKE_STATE, Bundle.EMPTY), bundle);
            }
        }
        ExtensionsKt.w(this.f12313T);
    }
}
