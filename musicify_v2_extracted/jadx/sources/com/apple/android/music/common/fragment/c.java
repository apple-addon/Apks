package com.apple.android.music.common.fragment;

import C3.c0;
import I3.C1304z;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.widget.DatePicker;
import androidx.fragment.app.DialogFragment;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationBirthdayFragment;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Objects;
import p024b0.D1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class c extends DialogFragment implements DatePickerDialog.OnDateSetListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1304z f41540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Date f41541b;

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        int i10;
        int i11;
        int i12;
        if (this.f41541b == null) {
            Calendar calendar = Calendar.getInstance();
            i10 = calendar.get(1);
            i11 = calendar.get(2);
            i12 = calendar.get(5);
        } else {
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTime(this.f41541b);
            i10 = calendar2.get(1);
            i11 = calendar2.get(2);
            i12 = calendar2.get(5);
        }
        return new DatePickerDialog(getActivity(), this, i10, i11, i12);
    }

    @Override // android.app.DatePickerDialog.OnDateSetListener
    public final void onDateSet(DatePicker datePicker, int i10, int i11, int i12) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i11 + 1);
        sb2.append("/");
        sb2.append(i12);
        try {
            Date date = new SimpleDateFormat("MM/dd/yyyy").parse(c0.a(i10, "/", sb2));
            Objects.toString(date);
            C1304z c1304z = this.f41540a;
            c1304z.getClass();
            int i13 = ChildAccountCreationBirthdayFragment.f43318e;
            if (date != null) {
                ((D1) c1304z.f7189a).invoke(date);
            }
        } catch (ParseException unused) {
        }
    }
}
