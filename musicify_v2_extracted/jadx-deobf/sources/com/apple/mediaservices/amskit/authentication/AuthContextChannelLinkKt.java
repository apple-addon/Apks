package com.apple.mediaservices.amskit.authentication;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m26487d2 = {"fromChannelLink", "Lcom/apple/mediaservices/amskit/authentication/AuthContext;", "Lcom/apple/mediaservices/amskit/authentication/AuthContext$Companion;", "linkParams", "", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AuthContextChannelLinkKt {
    public static final AuthContext fromChannelLink(AuthContext.Companion companion, String linkParams) {
        C19981l.m26525g(companion, "<this>");
        C19981l.m26525g(linkParams, "linkParams");
        com.apple.mediaservices.amskit.bindings.AuthContext authContextFromChannelLink = com.apple.mediaservices.amskit.bindings.AuthContext.fromChannelLink(linkParams);
        C19981l.m26524f(authContextFromChannelLink, "fromChannelLink(...)");
        return new AuthContext(authContextFromChannelLink);
    }
}
