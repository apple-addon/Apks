package Oa;

import android.R;
import android.os.Handler;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.widget.SwitchCompat;
import com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel;
import com.apple.android.music.settings.util.AuditToolCheckboxPreference;
import com.apple.android.music.utils.C4172s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f14889c;

    public /* synthetic */ b(Object obj, int i10, Object obj2) {
        this.f14887a = i10;
        this.f14888b = obj;
        this.f14889c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f14887a) {
            case 0:
                View viewFindViewById = ((W4.h) this.f14888b).f33215a.findViewById(R.id.checkbox);
                kotlin.jvm.internal.l.f(viewFindViewById, "findViewById(...)");
                SwitchCompat switchCompat = (SwitchCompat) viewFindViewById;
                final boolean zIsChecked = switchCompat.isChecked();
                Toast.makeText(((AuditToolCheckboxPreference) this.f14889c).f32921a, "Executing library audit operation repair: " + switchCompat.isChecked(), 0).show();
                new Handler().postDelayed(new Runnable() { // from class: Oa.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4172s c4172sA = C4172s.f51405c.a();
                        C4172s.a auditSource = C4172s.a.DEBUG_SETTINGS;
                        kotlin.jvm.internal.l.g(auditSource, "auditSource");
                        c4172sA.f(auditSource, -1L, zIsChecked);
                    }
                }, 3000L);
                break;
            default:
                ManageCollabViewModel.getLeaveCollabDialogBuilder$lambda$8((Long) this.f14888b, (ManageCollabViewModel) this.f14889c, view);
                break;
        }
    }
}
