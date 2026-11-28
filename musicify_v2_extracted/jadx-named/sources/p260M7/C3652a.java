package p260M7;

import android.os.Bundle;
import android.view.View;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.actionsheet.ActionSheetDialogFragment;
import com.apple.android.music.common.actionsheet.EnumC11600A;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.ArrayList;
import p196J4.C2775r4;
import p196J4.C2806x;
import p692ia.C19132a;
import p987z3.C25744w;
import p987z3.C25746y;

/* JADX INFO: renamed from: M7.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3652a extends C11931r {

    /* JADX INFO: renamed from: T */
    public final ActionSheetDialogFragment f12465T;

    /* JADX INFO: renamed from: U */
    public final ArrayList f12466U;

    /* JADX INFO: renamed from: V */
    public final CollectionItemView f12467V;

    /* JADX INFO: renamed from: W */
    public final CollectionItemView f12468W;

    /* JADX INFO: renamed from: M7.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f12469a;

        static {
            int[] iArr = new int[EnumC11600A.values().length];
            f12469a = iArr;
            try {
                iArr[EnumC11600A.PLAY_LESS_LIKE_THIS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12469a[EnumC11600A.PLAY_MORE_LIKE_THIS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C3652a(ActionSheetDialogFragment actionSheetDialogFragment, ArrayList arrayList, CollectionItemView collectionItemView, CollectionItemView collectionItemView2) {
        super(actionSheetDialogFragment.getContext(), null);
        this.f12465T = actionSheetDialogFragment;
        this.f12466U = arrayList;
        this.f12467V = collectionItemView;
        this.f12468W = collectionItemView2;
    }

    /* JADX INFO: renamed from: w0 */
    public static int m5655w0(C2806x c2806x, int i10) {
        C25744w c25744wMo4100c = c2806x.mo4100c();
        if (c25744wMo4100c != null) {
            C25746y c25746y = c25744wMo4100c.f88928d;
            Bundle bundle = c25746y != null ? c25746y.f89108J : null;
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

    @Override // com.apple.android.music.common.C11931r, com.apple.android.music.common.InterfaceC11571R0
    /* JADX INFO: renamed from: z */
    public final void mo2737z(int i10, View view, CollectionItemView collectionItemView) {
        EnumC11600A enumC11600A = (EnumC11600A) this.f12466U.get(i10);
        C2806x c2806x = C19132a.f61314f;
        if (c2806x != null) {
            Bundle bundle = new Bundle(1);
            int i11 = a.f12469a[enumC11600A.ordinal()];
            if (i11 == 1) {
                bundle.putInt(MediaSessionConstants.COMMAND_ARGUMENT_RADIO_LIKE_STATE, m5655w0(c2806x, 2));
                c2806x.m4128q0(new C2775r4(MediaSessionConstants.COMMAND_SET_RADIO_LIKE_STATE, Bundle.EMPTY), bundle);
            } else if (i11 == 2) {
                bundle.putInt(MediaSessionConstants.COMMAND_ARGUMENT_RADIO_LIKE_STATE, m5655w0(c2806x, 1));
                c2806x.m4128q0(new C2775r4(MediaSessionConstants.COMMAND_SET_RADIO_LIKE_STATE, Bundle.EMPTY), bundle);
            }
        }
        ExtensionsKt.m19317w(this.f12465T);
    }
}
