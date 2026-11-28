package com.apple.android.music.model;

import Z6.c;
import com.apple.android.music.typeadapter.SocialProfileFollowStatusTypeAdapter;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.JsonAdapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SocialProfileFollowResponse extends c {

    @JsonAdapter(SocialProfileFollowStatusTypeAdapter.class)
    @Expose
    public SocialProfileStatus followState;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @Expose
    public String f45539id;

    @Expose
    public String serviceErrorLabel;

    @Expose
    public String serviceErrorMessage;
}
