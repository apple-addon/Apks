package Gf;

import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent;
import com.apple.android.music.common.BaseActivityFragment;

/* JADX INFO: renamed from: Gf.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ViewOnClickListenerC1148a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5405b;

    public /* synthetic */ ViewOnClickListenerC1148a(Object obj, int i10) {
        this.f5404a = i10;
        this.f5405b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f5404a) {
            case 0:
                g gVar = (g) this.f5405b;
                EditText editText = gVar.f5416i;
                if (editText != null) {
                    Editable text = editText.getText();
                    if (text != null) {
                        text.clear();
                    }
                    gVar.q();
                    break;
                }
                break;
            default:
                BaseActivityFragment.onSVPlaylistSessionEvent$lambda$14((OnDuplicatesDialogEvent) this.f5405b, view);
                break;
        }
    }
}
