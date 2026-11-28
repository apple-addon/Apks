package p304Oa;

import android.R;
import android.os.Handler;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.widget.SwitchCompat;
import com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel;
import com.apple.android.music.settings.util.AuditToolCheckboxPreference;
import com.apple.android.music.utils.C15585s;
import kotlin.jvm.internal.C19981l;
import p462W4.C7415h;

/* JADX INFO: renamed from: Oa.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ViewOnClickListenerC4425b implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15076a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f15077b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f15078c;

    public /* synthetic */ ViewOnClickListenerC4425b(Object obj, int i10, Object obj2) {
        this.f15076a = i10;
        this.f15077b = obj;
        this.f15078c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f15076a) {
            case 0:
                View viewFindViewById = ((C7415h) this.f15077b).f33718a.findViewById(R.id.checkbox);
                C19981l.m26524f(viewFindViewById, "findViewById(...)");
                SwitchCompat switchCompat = (SwitchCompat) viewFindViewById;
                final boolean zIsChecked = switchCompat.isChecked();
                Toast.makeText(((AuditToolCheckboxPreference) this.f15078c).f33421a, "Executing library audit operation repair: " + switchCompat.isChecked(), 0).show();
                new Handler().postDelayed(new Runnable() { // from class: Oa.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        C15585s c15585sM19476a = C15585s.f52788c.m19476a();
                        C15585s.a auditSource = C15585s.a.DEBUG_SETTINGS;
                        C19981l.m26525g(auditSource, "auditSource");
                        c15585sM19476a.m19475f(auditSource, -1L, zIsChecked);
                    }
                }, 3000L);
                break;
            default:
                ManageCollabViewModel.getLeaveCollabDialogBuilder$lambda$8((Long) this.f15077b, (ManageCollabViewModel) this.f15078c, view);
                break;
        }
    }
}
