package p145Gf;

import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent;
import com.apple.android.music.common.BaseActivityFragment;

/* JADX INFO: renamed from: Gf.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ViewOnClickListenerC1673a implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5445a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5446b;

    public /* synthetic */ ViewOnClickListenerC1673a(Object obj, int i10) {
        this.f5445a = i10;
        this.f5446b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f5445a) {
            case 0:
                C1679g c1679g = (C1679g) this.f5446b;
                EditText editText = c1679g.f5457i;
                if (editText != null) {
                    Editable text = editText.getText();
                    if (text != null) {
                        text.clear();
                    }
                    c1679g.m2823q();
                    break;
                }
                break;
            default:
                BaseActivityFragment.onSVPlaylistSessionEvent$lambda$14((OnDuplicatesDialogEvent) this.f5446b, view);
                break;
        }
    }
}
