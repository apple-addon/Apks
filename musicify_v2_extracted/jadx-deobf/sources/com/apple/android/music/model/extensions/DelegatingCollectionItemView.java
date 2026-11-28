package com.apple.android.music.model.extensions;

import android.graphics.drawable.Drawable;
import androidx.databinding.InterfaceC8879h;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.MutableLiveData;
import bi.C10075n;
import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.ArtworkVariantsInfo;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.CoverArtworkRecipe;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.playback.model.PlaybackSource;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amsuikit.pageview.MVPDLinkQueryParameters;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b?\n\u0002\u0010\u001f\n\u0002\u0010\u001e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010%\n\u0002\u0010$\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u0093\u00022\u00020\u00012\b\u0012\u0004\u0012\u00020\u00010\u0002:\u0002\u0093\u0002B-\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\n\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u000f\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u000e¢\u0006\u0004\b\u001e\u0010\u001dJ\u0018\u0010 \u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0097\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\"H\u0096\u0001¢\u0006\u0004\b#\u0010$J\u0018\u0010&\u001a\n \u001f*\u0004\u0018\u00010%0%H\u0096\u0001¢\u0006\u0004\b&\u0010'J\u0018\u0010(\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0004\b(\u0010!J\u0010\u0010*\u001a\u00020)H\u0096\u0001¢\u0006\u0004\b*\u0010+J\u0018\u0010,\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0097\u0001¢\u0006\u0004\b,\u0010!J'\u0010,\u001a\t\u0018\u00010\u0006¢\u0006\u0002\b-2\u000e\u0010\u0015\u001a\n \u001f*\u0004\u0018\u00010\u00140\u0014H\u0097\u0001¢\u0006\u0004\b,\u0010.J\u0018\u0010/\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0004\b/\u0010!J'\u0010/\u001a\t\u0018\u00010\u0006¢\u0006\u0002\b-2\u000e\u0010\u0015\u001a\n \u001f*\u0004\u0018\u00010\u00140\u0014H\u0097\u0001¢\u0006\u0004\b/\u0010.J\u0018\u00100\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0004\b0\u0010!JR\u00102\u001a\n \u001f*\u0004\u0018\u00010\u00060\u000628\u00101\u001a(\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006 \u001f*\u0014\u0012\u000e\b\u0001\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u0005\"\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0004\b2\u00103J6\u00104\u001a(\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006 \u001f*\u0014\u0012\u000e\b\u0001\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u0005H\u0097\u0001¢\u0006\u0004\b4\u00105J\u0010\u00106\u001a\u00020\"H\u0096\u0001¢\u0006\u0004\b6\u0010$J\u0018\u00108\u001a\u00020\u000e2\u0006\u00107\u001a\u00020\"H\u0096\u0001¢\u0006\u0004\b8\u00109J\u0010\u0010:\u001a\u00020\"H\u0096\u0001¢\u0006\u0004\b:\u0010$J\u0018\u0010<\u001a\u00020\u000e2\u0006\u0010;\u001a\u00020\"H\u0096\u0001¢\u0006\u0004\b<\u00109J\u0018\u0010?\u001a\u00020\u000e2\u0006\u0010>\u001a\u00020=H\u0096\u0001¢\u0006\u0004\b?\u0010@J\u0010\u0010A\u001a\u00020=H\u0096\u0001¢\u0006\u0004\bA\u0010BJ\u0018\u0010C\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0004\bC\u0010!J\u0018\u0010D\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0097\u0001¢\u0006\u0004\bD\u0010!J\u0018\u0010E\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0097\u0001¢\u0006\u0004\bE\u0010!J\u0018\u0010F\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0097\u0001¢\u0006\u0004\bF\u0010!J\u0018\u0010G\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0097\u0001¢\u0006\u0004\bG\u0010!J\u0018\u0010H\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0097\u0001¢\u0006\u0004\bH\u0010!J\u0018\u0010I\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0004\bI\u0010!J \u0010K\u001a\u00020\u000e2\u000e\u0010J\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0004\bK\u0010\u0010J\u0010\u0010L\u001a\u00020\bH\u0097\u0001¢\u0006\u0004\bL\u0010MJ\u0018\u0010N\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0004\bN\u0010!J\u0010\u0010O\u001a\u00020\bH\u0097\u0001¢\u0006\u0004\bO\u0010MJ\u0010\u0010P\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\bP\u0010MJ\u0010\u0010Q\u001a\u00020\bH\u0097\u0001¢\u0006\u0004\bQ\u0010MJ\u0010\u0010R\u001a\u00020\"H\u0096\u0001¢\u0006\u0004\bR\u0010$J \u0010T\u001a\u00020\u000e2\u000e\u0010S\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0004\bT\u0010\u0010J0\u0010T\u001a\u00020\u000e2\u000e\u0010S\u001a\n \u001f*\u0004\u0018\u00010\u00060\u00062\u000e\u0010\u0015\u001a\n \u001f*\u0004\u0018\u00010\u00140\u0014H\u0096\u0001¢\u0006\u0004\bT\u0010\u0016J\u0010\u0010U\u001a\u00020=H\u0096\u0001¢\u0006\u0004\bU\u0010BJ\u0010\u0010V\u001a\u00020=H\u0096\u0001¢\u0006\u0004\bV\u0010BJ\u0018\u0010X\u001a\u00020\u000e2\u0006\u0010W\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\bX\u0010YJ\u0018\u0010[\u001a\u00020\u000e2\u0006\u0010Z\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b[\u0010YJ\u0010\u0010\\\u001a\u00020\"H\u0097\u0001¢\u0006\u0004\b\\\u0010$J\u0010\u0010]\u001a\u00020\"H\u0096\u0001¢\u0006\u0004\b]\u0010$J\u0010\u0010^\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b^\u0010MJ\u0017\u0010`\u001a\t\u0018\u00010_¢\u0006\u0002\b-H\u0097\u0001¢\u0006\u0004\b`\u0010aJ!\u0010c\u001a\u00020\u000e2\u000f\b\u0001\u0010b\u001a\t\u0018\u00010\u0006¢\u0006\u0002\b-H\u0096\u0001¢\u0006\u0004\bc\u0010\u0010J\u0010\u0010d\u001a\u00020)H\u0097\u0001¢\u0006\u0004\bd\u0010+J\u0018\u0010f\u001a\u00020\u000e2\u0006\u0010e\u001a\u00020)H\u0096\u0001¢\u0006\u0004\bf\u0010gJ\u0018\u0010h\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0004\bh\u0010!J\u0018\u0010i\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0004\bi\u0010!J \u0010k\u001a\u00020\u000e2\u000e\u0010j\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0004\bk\u0010\u0010J\u0010\u0010l\u001a\u00020\bH\u0097\u0001¢\u0006\u0004\bl\u0010MJ\u0010\u0010m\u001a\u00020\bH\u0097\u0001¢\u0006\u0004\bm\u0010MJ\u0018\u0010o\u001a\u00020\u000e2\u0006\u0010n\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\bo\u0010YJ \u0010q\u001a\u00020\u000e2\u000e\u0010p\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0004\bq\u0010\u0010J \u0010s\u001a\u00020\u000e2\u000e\u0010r\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0004\bs\u0010\u0010J\u0010\u0010t\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\bt\u0010MJ\u0010\u0010u\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\bu\u0010MJ\u0010\u0010v\u001a\u00020=H\u0096\u0001¢\u0006\u0004\bv\u0010BJ\u0010\u0010w\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\bw\u0010MJ\u0010\u0010x\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\bx\u0010MJ\u0018\u0010y\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0004\by\u0010!J \u0010{\u001a\u00020\u000e2\u000e\u0010z\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0004\b{\u0010\u0010J\u0010\u0010|\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b|\u0010MJ\u0010\u0010}\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b}\u0010MJ\u0018\u0010~\u001a\u00020\u000e2\u0006\u0010}\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b~\u0010YJ\u0010\u0010\u007f\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b\u007f\u0010MJ\u001b\u0010\u0081\u0001\u001a\u00020\u000e2\u0007\u0010\u0080\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\b\u0081\u0001\u0010YJ\u0012\u0010\u0082\u0001\u001a\u00020\bH\u0097\u0001¢\u0006\u0005\b\u0082\u0001\u0010MJ\u0012\u0010\u0083\u0001\u001a\u00020)H\u0096\u0001¢\u0006\u0005\b\u0083\u0001\u0010+J\u001b\u0010\u0085\u0001\u001a\u00020\u000e2\u0007\u0010\u0084\u0001\u001a\u00020)H\u0096\u0001¢\u0006\u0005\b\u0085\u0001\u0010gJ\u001a\u0010\u0086\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\b\u0086\u0001\u0010!J#\u0010\u0088\u0001\u001a\u00020\u000e2\u000f\u0010\u0087\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\b\u0088\u0001\u0010\u0010J\u001a\u0010\u0089\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\b\u0089\u0001\u0010!J#\u0010\u008b\u0001\u001a\u00020\u000e2\u000f\u0010\u008a\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\b\u008b\u0001\u0010\u0010J\u001a\u0010\u008c\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\b\u008c\u0001\u0010!J#\u0010\u008e\u0001\u001a\u00020\u000e2\u000f\u0010\u008d\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\b\u008e\u0001\u0010\u0010J\u0012\u0010\u008f\u0001\u001a\u00020\"H\u0096\u0001¢\u0006\u0005\b\u008f\u0001\u0010$J\u001b\u0010\u0091\u0001\u001a\u00020\u000e2\u0007\u0010\u0090\u0001\u001a\u00020\"H\u0096\u0001¢\u0006\u0005\b\u0091\u0001\u00109J\u001b\u0010\u0093\u0001\u001a\u00020\u000e2\u0007\u0010\u0092\u0001\u001a\u00020\"H\u0096\u0001¢\u0006\u0005\b\u0093\u0001\u00109J\u0012\u0010\u0094\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\b\u0094\u0001\u0010MJ\u001b\u0010\u0096\u0001\u001a\u00020\u000e2\u0007\u0010\u0095\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\b\u0096\u0001\u0010YJ\u0012\u0010\u0097\u0001\u001a\u00020\"H\u0096\u0001¢\u0006\u0005\b\u0097\u0001\u0010$J\u001a\u0010\u0098\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\b\u0098\u0001\u0010!J#\u0010\u009a\u0001\u001a\u00020\u000e2\u000f\u0010\u0099\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\b\u009a\u0001\u0010\u0010J\u0012\u0010\u009b\u0001\u001a\u00020\"H\u0096\u0001¢\u0006\u0005\b\u009b\u0001\u0010$J\u0012\u0010\u009c\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\b\u009c\u0001\u0010MJ#\u0010\u009e\u0001\u001a\u00020\u000e2\u000f\u0010\u009d\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00010\u0001H\u0096\u0001¢\u0006\u0005\b\u009e\u0001\u0010\fJ9\u0010¡\u0001\u001a(\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00010\u0001 \u001f*\u0013\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00010\u0001\u0018\u00010 \u00010\u009f\u0001H\u0096\u0001¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u001b\u0010¤\u0001\u001a\u00020\u000e2\u0007\u0010£\u0001\u001a\u00020\"H\u0096\u0001¢\u0006\u0005\b¤\u0001\u00109J\u0012\u0010¥\u0001\u001a\u00020\"H\u0096\u0001¢\u0006\u0005\b¥\u0001\u0010$J#\u0010¦\u0001\u001a\u00020\u000e2\u000f\u0010£\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\b¦\u0001\u0010\u0010J\u0019\u0010§\u0001\u001a\t\u0018\u00010\u0006¢\u0006\u0002\b-H\u0097\u0001¢\u0006\u0005\b§\u0001\u0010!J8\u0010¨\u0001\u001a(\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006 \u001f*\u0014\u0012\u000e\b\u0001\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u0005H\u0096\u0001¢\u0006\u0005\b¨\u0001\u00105JA\u0010ª\u0001\u001a\u00020\u000e2-\u0010©\u0001\u001a(\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006 \u001f*\u0014\u0012\u000e\b\u0001\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u0005H\u0096\u0001¢\u0006\u0005\bª\u0001\u0010\u0013J\u001d\u0010¬\u0001\u001a\f \u001f*\u0005\u0018\u00010«\u00010«\u0001H\u0096\u0001¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J&\u0010¯\u0001\u001a\u00020\u000e2\u0011\u0010®\u0001\u001a\f \u001f*\u0005\u0018\u00010«\u00010«\u0001H\u0096\u0001¢\u0006\u0006\b¯\u0001\u0010°\u0001J\u001d\u0010²\u0001\u001a\f \u001f*\u0005\u0018\u00010±\u00010±\u0001H\u0096\u0001¢\u0006\u0006\b²\u0001\u0010³\u0001J&\u0010µ\u0001\u001a\u00020\u000e2\u0011\u0010´\u0001\u001a\f \u001f*\u0005\u0018\u00010±\u00010±\u0001H\u0096\u0001¢\u0006\u0006\bµ\u0001\u0010¶\u0001J\u0012\u0010·\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\b·\u0001\u0010MJ\u001b\u0010¹\u0001\u001a\u00020\u000e2\u0007\u0010¸\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\b¹\u0001\u0010YJ\u001b\u0010»\u0001\u001a\u00020\u000e2\u0007\u0010º\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\b»\u0001\u0010YJ\u0012\u0010¼\u0001\u001a\u00020\bH\u0097\u0001¢\u0006\u0005\b¼\u0001\u0010MJ\u0012\u0010½\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\b½\u0001\u0010MJ\u001b\u0010¿\u0001\u001a\u00020\u000e2\u0007\u0010¾\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\b¿\u0001\u0010YJ#\u0010Á\u0001\u001a\u00020\u000e2\u000f\u0010À\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\bÁ\u0001\u0010\u0010J\u001a\u0010Â\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\bÂ\u0001\u0010!J\u0012\u0010Ã\u0001\u001a\u00020=H\u0096\u0001¢\u0006\u0005\bÃ\u0001\u0010BJ\u001b\u0010Å\u0001\u001a\u00020\u000e2\u0007\u0010Ä\u0001\u001a\u00020=H\u0096\u0001¢\u0006\u0005\bÅ\u0001\u0010@J\u001a\u0010Æ\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\bÆ\u0001\u0010!J#\u0010È\u0001\u001a\u00020\u000e2\u000f\u0010Ç\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\bÈ\u0001\u0010\u0010J\u001a\u0010É\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\bÉ\u0001\u0010!J\u001a\u0010Ê\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\bÊ\u0001\u0010!J\u001a\u0010Ë\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\bË\u0001\u0010!J\u001a\u0010Ì\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\bÌ\u0001\u0010!J\u001a\u0010Í\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\bÍ\u0001\u0010!J\u001a\u0010Î\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\bÎ\u0001\u0010!J\u001a\u0010Ï\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\bÏ\u0001\u0010!J#\u0010Ñ\u0001\u001a\u00020\u000e2\u000f\u0010Ð\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\bÑ\u0001\u0010\u0010J\u001a\u0010Ò\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\bÒ\u0001\u0010!J#\u0010Ô\u0001\u001a\u00020\u000e2\u000f\u0010Ó\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\bÔ\u0001\u0010\u0010J8\u0010Õ\u0001\u001a(\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006 \u001f*\u0014\u0012\u000e\b\u0001\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u0005H\u0096\u0001¢\u0006\u0005\bÕ\u0001\u00105JA\u0010×\u0001\u001a\u00020\u000e2-\u0010Ö\u0001\u001a(\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006 \u001f*\u0014\u0012\u000e\b\u0001\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u0005H\u0096\u0001¢\u0006\u0005\b×\u0001\u0010\u0013J\u0012\u0010Ø\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\bØ\u0001\u0010MJ\u001a\u0010Ù\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\bÙ\u0001\u0010!J#\u0010Û\u0001\u001a\u00020\u000e2\u000f\u0010Ú\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\bÛ\u0001\u0010\u0010J3\u0010Û\u0001\u001a\u00020\u000e2\u000e\b\u0001\u0010Ü\u0001\u001a\u00070\u0014¢\u0006\u0002\b-2\u000e\b\u0001\u0010Ý\u0001\u001a\u00070\u0006¢\u0006\u0002\b-H\u0096\u0001¢\u0006\u0006\bÛ\u0001\u0010Þ\u0001J\u001a\u0010ß\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\bß\u0001\u0010!J]\u0010â\u0001\u001aL\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00140\u0014\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00060\u0006 \u001f*$\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00140\u0014\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00060\u00060á\u0001¢\u0006\u0002\b-0à\u0001¢\u0006\u0002\b-H\u0097\u0001¢\u0006\u0006\bâ\u0001\u0010ã\u0001J\u0012\u0010ä\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\bä\u0001\u0010MJ\u001b\u0010å\u0001\u001a\u00020\u000e2\u0007\u0010ä\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\bå\u0001\u0010YJ\u001b\u0010ç\u0001\u001a\u00020\u000e2\u0007\u0010æ\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\bç\u0001\u0010YJ\u0012\u0010è\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\bè\u0001\u0010MJ\u001a\u0010é\u0001\u001a\n \u001f*\u0004\u0018\u00010\u00060\u0006H\u0096\u0001¢\u0006\u0005\bé\u0001\u0010!J\u001b\u0010ë\u0001\u001a\u00020\u000e2\u0007\u0010ê\u0001\u001a\u00020\"H\u0096\u0001¢\u0006\u0005\bë\u0001\u00109J\u0012\u0010ì\u0001\u001a\u00020\"H\u0096\u0001¢\u0006\u0005\bì\u0001\u0010$J\u001b\u0010î\u0001\u001a\u00020\u000e2\u0007\u0010í\u0001\u001a\u00020\"H\u0096\u0001¢\u0006\u0005\bî\u0001\u00109J\u0012\u0010ï\u0001\u001a\u00020\"H\u0096\u0001¢\u0006\u0005\bï\u0001\u0010$J\u001b\u0010ñ\u0001\u001a\u00020\u000e2\u0007\u0010ð\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\bñ\u0001\u0010YJ\u0012\u0010ò\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\bò\u0001\u0010MJ\u0012\u0010ó\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\bó\u0001\u0010MJ\u001b\u0010õ\u0001\u001a\u00020\u000e2\u0007\u0010ô\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\bõ\u0001\u0010YJ\u0012\u0010ö\u0001\u001a\u00020=H\u0096\u0001¢\u0006\u0005\bö\u0001\u0010BJ\u001b\u0010ø\u0001\u001a\u00020\u000e2\u0007\u0010÷\u0001\u001a\u00020=H\u0096\u0001¢\u0006\u0005\bø\u0001\u0010@J\u001b\u0010ù\u0001\u001a\u00020\u000e2\u0007\u0010í\u0001\u001a\u00020\"H\u0096\u0001¢\u0006\u0005\bù\u0001\u00109J\u0012\u0010ú\u0001\u001a\u00020\"H\u0096\u0001¢\u0006\u0005\bú\u0001\u0010$J\u001b\u0010ü\u0001\u001a\u00020\u000e2\u0007\u0010û\u0001\u001a\u00020\"H\u0096\u0001¢\u0006\u0005\bü\u0001\u00109J\u0012\u0010ý\u0001\u001a\u00020\"H\u0096\u0001¢\u0006\u0005\bý\u0001\u0010$J\u0012\u0010þ\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\bþ\u0001\u0010MJ\u001b\u0010\u0080\u0002\u001a\u00020\u000e2\u0007\u0010ÿ\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\b\u0080\u0002\u0010YJ\u0012\u0010ÿ\u0001\u001a\u00020\bH\u0096\u0001¢\u0006\u0005\bÿ\u0001\u0010MJ\u0012\u0010\u0081\u0002\u001a\u00020\"H\u0096\u0001¢\u0006\u0005\b\u0081\u0002\u0010$J\u001b\u0010\u0083\u0002\u001a\u00020\u000e2\u0007\u0010\u0082\u0002\u001a\u00020\"H\u0096\u0001¢\u0006\u0005\b\u0083\u0002\u00109J\u0012\u0010\u0084\u0002\u001a\u00020=H\u0096\u0001¢\u0006\u0005\b\u0084\u0002\u0010BJ\u001b\u0010\u0085\u0002\u001a\u00020\u000e2\u0007\u0010\u0084\u0002\u001a\u00020=H\u0096\u0001¢\u0006\u0005\b\u0085\u0002\u0010@J\u0012\u0010\u0086\u0002\u001a\u00020=H\u0096\u0001¢\u0006\u0005\b\u0086\u0002\u0010BJ\u001b\u0010\u0088\u0002\u001a\u00020\u000e2\u0007\u0010\u0087\u0002\u001a\u00020=H\u0096\u0001¢\u0006\u0005\b\u0088\u0002\u0010@J&\u0010\u008b\u0002\u001a\u00020\u000e2\u0011\u0010\u008a\u0002\u001a\f \u001f*\u0005\u0018\u00010\u0089\u00020\u0089\u0002H\u0096\u0001¢\u0006\u0006\b\u008b\u0002\u0010\u008c\u0002J&\u0010\u008d\u0002\u001a\u00020\u000e2\u0011\u0010\u008a\u0002\u001a\f \u001f*\u0005\u0018\u00010\u0089\u00020\u0089\u0002H\u0096\u0001¢\u0006\u0006\b\u008d\u0002\u0010\u008c\u0002J\u001b\u0010\u008e\u0002\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0005\b\u008e\u0002\u0010\u0010J \u0010\u008e\u0002\u001a\u00020\u000e2\r\u0010\u008f\u0002\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0005\b\u008e\u0002\u0010\u0013R\u0015\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010\u0090\u0002R!\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u0091\u0002R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010\u0092\u0002¨\u0006\u0094\u0002"}, m26487d2 = {"Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;", "Lcom/apple/android/music/model/CollectionItemView;", "Lcom/apple/android/music/model/extensions/Delegator;", LookupType.ITEM, "Landroidx/lifecycle/MutableLiveData;", "", "", "liveImageUrls", "", "alwaysPostImageUrls", "<init>", "(Lcom/apple/android/music/model/CollectionItemView;Landroidx/lifecycle/MutableLiveData;Z)V", "(Lcom/apple/android/music/model/CollectionItemView;)V", "imageUrl", "", "setImageUrl", "(Ljava/lang/String;)V", "urls", "setImageUrls", "([Ljava/lang/String;)V", "Lcom/apple/android/music/model/ArtworkVariantType;", "variantType", "(Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V", "getDelegate", "()Lcom/apple/android/music/model/CollectionItemView;", "Landroidx/lifecycle/H;", "getLiveImageUrls", "()Landroidx/lifecycle/H;", "notifyInitialImageUrl", "()V", "notifyWithoutArtworkToken", "kotlin.jvm.PlatformType", "getCaption", "()Ljava/lang/String;", "", "getContentType", "()I", "Landroid/graphics/drawable/Drawable;", "getIconDrawable", "()Landroid/graphics/drawable/Drawable;", "getId", "", "getImageAspectRatio", "()F", "getImageUrl", "Lkotlin/jvm/internal/EnhancedNullability;", "(Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;", "getImageUrlCacheKey", "getSecondaryImageUrl", "types", "getImageUrlWithEditorialType", "([Ljava/lang/String;)Ljava/lang/String;", "getImageUrls", "()[Ljava/lang/String;", "getPosition", "position", "setPosition", "(I)V", "getPositionInPlaylist", "positionInPlaylist", "setPositionInPlaylist", "", "playlistItemPersistentId", "setPlaylistItemPersistentId", "(J)V", "getPlaylistItemPersistentId", "()J", "getShortUrl", "getSubTitle", "getSecondarySubTitle", "getStationProviderName", "getTitle", "getDescription", "getUrl", "url", "setUrl", "isDownloaded", "()Z", "getLabel", "isExplicit", "isPlayableContent", "isInLibrary", "getLibraryContainerState", "cacheKey", "setImageUrlCacheKey", "getPersistentId", "getCollectionPersistentId", "inLibrary", "setInLibrary", "(Z)V", PlaybackSource.DOWNLOADED, "setDownloaded", "getLikeState", "getPinAction", "isPinned", "Lcom/apple/android/music/model/ArtworkVariantsInfo;", "getArtworkVariantsInfo", "()Lcom/apple/android/music/model/ArtworkVariantsInfo;", "artworkVariantsInfo", "setArtworkVariantsInfo", "getProgress", "progress", "setProgress", "(F)V", "getRoomUrl", "getShortDescription", "subTitle", "setSubTitle", "isFollowing", "isLoading", "following", "setFollowing", AMSException.ErrorDescription, "setDescription", "title", "setTitle", "isAvailable", "isFolder", "getParentPersistentId", "isLinkExternal", "isSmart", "getRecommendationId", "recommendationId", "setRecommendationId", "isCompact", "isSmartGenius", "setIsSmartGenius", "isDividerVisible", "visible", "setDividerVisible", "isPopular", "getPopularity", "popularity", "setPopularity", "getWorkName", "workName", "setWorkName", "getMovementName", "movementName", "setMovementName", "getPieceId", "pieceId", "setPieceId", "getShowWorkAsDisplayName", "showWorkAsDisplayName", "setShowWorkAsDisplayName", "number", "setMovementNumber", "isImpressionEnabled", "enabled", "setImpressionEnabled", "getKind", "getWorkArtistName", "workArtist", "setWorkArtist", "getMovementNumber", "isGroupedCollection", "profile", "addSocialProfile", "", "", "getSocialProfiles", "()Ljava/util/Collection;", TtmlNode.ATTR_TTS_COLOR, "setBackgroundColor", "getBackgroundColor", "setArtworkBGColor", "getArtworkBGColor", "getArtworkJoeColors", "joeColors", "setArtworkJoeColors", "Lcom/apple/android/music/model/CoverArtworkRecipe;", "getCoverArtworkRecipe", "()Lcom/apple/android/music/model/CoverArtworkRecipe;", "recipe", "setCoverArtworkRecipe", "(Lcom/apple/android/music/model/CoverArtworkRecipe;)V", "Lcom/apple/android/music/model/SocialProfileStatus;", "getSocialProfileFollowStatus", "()Lcom/apple/android/music/model/SocialProfileStatus;", EmojiClass.COLUMN_EMOJI_STATUS, "setSocialProfileFollowStatus", "(Lcom/apple/android/music/model/SocialProfileStatus;)V", "isSharedPlaylist", "isPublic", "setSharedPlaylist", "editable", "setEditable", "isEditable", "isHiddenOnSocialProfile", "isHidden", "setHiddenOnSocialProfile", "reason", "setReason", "getReason", "getFileSize", "fileSize", "setFileSize", "getCropCode", "cropCode", "setCropCode", "getContentTitle1", "getContentBody1", "getContentTitle2", "getContentBody2", "getContentTitle3", "getContentBody3", "getSectionName", "sectionName", "setSectionName", "getSectionTitle", "sectionTitle", "setSectionTitle", "getFormerIds", "formerIds", "setFormerIds", "isPreOrder", "getCollectionId", PersonalSocialProfile.Attribute.ARTWORK_TOKEN, "setArtworkToken", "type", MVPDLinkQueryParameters.TOKEN, "(Lcom/apple/android/music/model/ArtworkVariantType;Ljava/lang/String;)V", "getArtworkToken", "", "", "getAllArtworkTokens", "()Ljava/util/Map;", "isPlaying", "setPlaying", "hasExtraBackgroundColor", "setHasExtraBackgroundColor", "getHasExtraBackgroundColor", "getNameRaw", "searchWeight", "setSearchWeight", "getSearchWeight", "audioTraits", "setAudioTraits", "getAudioTraits", "IsMediaKindVideo", "setIsMediaKindVideo", "getIsMediaKindVideo", "getIsMasteredForItunes", "isMasteredForItunes", "setIsMasteredForItunes", "getReportingAdamId", "reportingAdamId", "setReportingAdamId", "setCachedAudioTraits", "getCachedAudioTraits", "audioTrait", "setDownloadedAudioTrait", "getDownloadedAudioTrait", "isArtistUploadedContent", "isFromCollaborativeContainer", "setIsFromCollaborativeContainer", "containerCollaboratorStatus", "collaboratorStatus", "setContainerCollaboratorStatus", "reactionCount", "setReactionCount", "getAssetAdamId", "assetAdamId", "setAssetAdamId", "Landroidx/databinding/h$a;", "callback", "addOnPropertyChangedCallback", "(Landroidx/databinding/h$a;)V", "removeOnPropertyChangedCallback", "post", "imageUrls", "Lcom/apple/android/music/model/CollectionItemView;", "Landroidx/lifecycle/MutableLiveData;", "Z", "Companion", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class DelegatingCollectionItemView implements CollectionItemView, Delegator<CollectionItemView> {
    private static final String TAG = "DelegatingCollectionItemView";
    private final boolean alwaysPostImageUrls;
    private final CollectionItemView item;
    private final MutableLiveData<String[]> liveImageUrls;

    public DelegatingCollectionItemView(CollectionItemView item, MutableLiveData<String[]> liveImageUrls, boolean z10) {
        C19981l.m26525g(item, "item");
        C19981l.m26525g(liveImageUrls, "liveImageUrls");
        this.item = item;
        this.liveImageUrls = liveImageUrls;
        this.alwaysPostImageUrls = z10;
    }

    private final void post(String imageUrl) {
        if (!this.liveImageUrls.hasObservers() && !this.alwaysPostImageUrls) {
            this.item.getTitle();
        } else if (imageUrl != null) {
            this.liveImageUrls.postValue(new String[]{imageUrl});
        } else {
            this.liveImageUrls.postValue(null);
        }
    }

    @Override // com.apple.android.music.model.CollectionItemView, androidx.databinding.InterfaceC8879h
    public void addOnPropertyChangedCallback(InterfaceC8879h.a callback) {
        this.item.addOnPropertyChangedCallback(callback);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void addSocialProfile(CollectionItemView profile) {
        this.item.addSocialProfile(profile);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int containerCollaboratorStatus() {
        return this.item.containerCollaboratorStatus();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public Map<ArtworkVariantType, String> getAllArtworkTokens() {
        Map<ArtworkVariantType, String> allArtworkTokens = this.item.getAllArtworkTokens();
        C19981l.m26524f(allArtworkTokens, "getAllArtworkTokens(...)");
        return allArtworkTokens;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getArtworkBGColor() {
        return this.item.getArtworkBGColor();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String[] getArtworkJoeColors() {
        return this.item.getArtworkJoeColors();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getArtworkToken() {
        return this.item.getArtworkToken();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public ArtworkVariantsInfo getArtworkVariantsInfo() {
        return this.item.getArtworkVariantsInfo();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public long getAssetAdamId() {
        return this.item.getAssetAdamId();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getAudioTraits() {
        return this.item.getAudioTraits();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getBackgroundColor() {
        return this.item.getBackgroundColor();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getCachedAudioTraits() {
        return this.item.getCachedAudioTraits();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getCaption() {
        return this.item.getCaption();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getCollectionId() {
        return this.item.getCollectionId();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public long getCollectionPersistentId() {
        return this.item.getCollectionPersistentId();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getContentBody1() {
        return this.item.getContentBody1();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getContentBody2() {
        return this.item.getContentBody2();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getContentBody3() {
        return this.item.getContentBody3();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getContentTitle1() {
        return this.item.getContentTitle1();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getContentTitle2() {
        return this.item.getContentTitle2();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getContentTitle3() {
        return this.item.getContentTitle3();
    }

    @Override // com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
        return this.item.getContentType();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public CoverArtworkRecipe getCoverArtworkRecipe() {
        return this.item.getCoverArtworkRecipe();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getCropCode() {
        return this.item.getCropCode();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getDescription() {
        return this.item.getDescription();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getDownloadedAudioTrait() {
        return this.item.getDownloadedAudioTrait();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public long getFileSize() {
        return this.item.getFileSize();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String[] getFormerIds() {
        return this.item.getFormerIds();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean getHasExtraBackgroundColor() {
        return this.item.getHasExtraBackgroundColor();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public Drawable getIconDrawable() {
        return this.item.getIconDrawable();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getId() {
        return this.item.getId();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public float getImageAspectRatio() {
        return this.item.getImageAspectRatio();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getImageUrl() {
        return this.item.getImageUrl();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getImageUrlCacheKey() {
        return this.item.getImageUrlCacheKey();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getImageUrlWithEditorialType(String... types) {
        return this.item.getImageUrlWithEditorialType(types);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String[] getImageUrls() {
        return this.item.getImageUrls();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean getIsMasteredForItunes() {
        return this.item.getIsMasteredForItunes();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean getIsMediaKindVideo() {
        return this.item.getIsMediaKindVideo();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getKind() {
        return this.item.getKind();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getLabel() {
        return this.item.getLabel();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getLibraryContainerState() {
        return this.item.getLibraryContainerState();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getLikeState() {
        return this.item.getLikeState();
    }

    public final AbstractC9138H<String[]> getLiveImageUrls() {
        return this.liveImageUrls;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getMovementName() {
        return this.item.getMovementName();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getMovementNumber() {
        return this.item.getMovementNumber();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getNameRaw() {
        return this.item.getNameRaw();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public long getParentPersistentId() {
        return this.item.getParentPersistentId();
    }

    @Override // com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.PlaybackItem
    public long getPersistentId() {
        return this.item.getPersistentId();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getPieceId() {
        return this.item.getPieceId();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getPinAction() {
        return this.item.getPinAction();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public long getPlaylistItemPersistentId() {
        return this.item.getPlaylistItemPersistentId();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public float getPopularity() {
        return this.item.getPopularity();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getPosition() {
        return this.item.getPosition();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getPositionInPlaylist() {
        return this.item.getPositionInPlaylist();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public float getProgress() {
        return this.item.getProgress();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getReason() {
        return this.item.getReason();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getRecommendationId() {
        return this.item.getRecommendationId();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public long getReportingAdamId() {
        return this.item.getReportingAdamId();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getRoomUrl() {
        return this.item.getRoomUrl();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getSearchWeight() {
        return this.item.getSearchWeight();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getSecondaryImageUrl() {
        return this.item.getSecondaryImageUrl();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getSecondarySubTitle() {
        return this.item.getSecondarySubTitle();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getSectionName() {
        return this.item.getSectionName();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getSectionTitle() {
        return this.item.getSectionTitle();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getShortDescription() {
        return this.item.getShortDescription();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getShortUrl() {
        return this.item.getShortUrl();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public int getShowWorkAsDisplayName() {
        return this.item.getShowWorkAsDisplayName();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public SocialProfileStatus getSocialProfileFollowStatus() {
        return this.item.getSocialProfileFollowStatus();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public Collection<CollectionItemView> getSocialProfiles() {
        return this.item.getSocialProfiles();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getStationProviderName() {
        return this.item.getStationProviderName();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getSubTitle() {
        return this.item.getSubTitle();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getTitle() {
        return this.item.getTitle();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getUrl() {
        return this.item.getUrl();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getWorkArtistName() {
        return this.item.getWorkArtistName();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getWorkName() {
        return this.item.getWorkName();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isArtistUploadedContent() {
        return this.item.isArtistUploadedContent();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isAvailable() {
        return this.item.isAvailable();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isCompact() {
        return this.item.isCompact();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isDividerVisible() {
        return this.item.isDividerVisible();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isDownloaded() {
        return this.item.isDownloaded();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isEditable() {
        return this.item.isEditable();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isExplicit() {
        return this.item.isExplicit();
    }

    @Override // com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public boolean isFolder() {
        return this.item.isFolder();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isFollowing() {
        return this.item.isFollowing();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isFromCollaborativeContainer() {
        return this.item.isFromCollaborativeContainer();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isGroupedCollection() {
        return this.item.isGroupedCollection();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isHiddenOnSocialProfile() {
        return this.item.isHiddenOnSocialProfile();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isImpressionEnabled() {
        return this.item.isImpressionEnabled();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isInLibrary() {
        return this.item.isInLibrary();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isLinkExternal() {
        return this.item.isLinkExternal();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isLoading() {
        return this.item.isLoading();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isPinned() {
        return this.item.isPinned();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isPlayableContent() {
        return this.item.isPlayableContent();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isPlaying() {
        return this.item.isPlaying();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isPopular() {
        return this.item.isPopular();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isPreOrder() {
        return this.item.isPreOrder();
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public boolean isSharedPlaylist() {
        return this.item.isSharedPlaylist();
    }

    @Override // com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public boolean isSmart() {
        return this.item.isSmart();
    }

    @Override // com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public boolean isSmartGenius() {
        return this.item.isSmartGenius();
    }

    public final void notifyInitialImageUrl() {
        this.item.getArtworkToken();
        this.item.getImageUrl();
        Arrays.toString(this.item.getImageUrls());
        this.liveImageUrls.postValue(this.item.getImageUrl() != null ? new String[]{this.item.getImageUrl()} : this.item.getImageUrls());
    }

    public final void notifyWithoutArtworkToken() {
        this.item.getArtworkToken();
        this.item.getImageUrl();
        Arrays.toString(this.item.getImageUrls());
        if (this.item.getImageUrls() != null) {
            this.liveImageUrls.postValue(this.item.getImageUrls());
        } else {
            post(this.item.getImageUrl());
        }
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public long reactionCount() {
        return this.item.reactionCount();
    }

    @Override // com.apple.android.music.model.CollectionItemView, androidx.databinding.InterfaceC8879h
    public void removeOnPropertyChangedCallback(InterfaceC8879h.a callback) {
        this.item.removeOnPropertyChangedCallback(callback);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setArtworkBGColor(String color) {
        this.item.setArtworkBGColor(color);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setArtworkJoeColors(String[] joeColors) {
        this.item.setArtworkJoeColors(joeColors);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setArtworkToken(ArtworkVariantType type, String token) {
        C19981l.m26525g(type, "type");
        C19981l.m26525g(token, "token");
        this.item.setArtworkToken(type, token);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setArtworkVariantsInfo(String artworkVariantsInfo) {
        this.item.setArtworkVariantsInfo(artworkVariantsInfo);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setAssetAdamId(long assetAdamId) {
        this.item.setAssetAdamId(assetAdamId);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setAudioTraits(int audioTraits) {
        this.item.setAudioTraits(audioTraits);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setBackgroundColor(int color) {
        this.item.setBackgroundColor(color);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setCachedAudioTraits(int audioTraits) {
        this.item.setCachedAudioTraits(audioTraits);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setContainerCollaboratorStatus(int collaboratorStatus) {
        this.item.setContainerCollaboratorStatus(collaboratorStatus);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setCoverArtworkRecipe(CoverArtworkRecipe recipe) {
        this.item.setCoverArtworkRecipe(recipe);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setCropCode(String cropCode) {
        this.item.setCropCode(cropCode);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setDescription(String description) {
        this.item.setDescription(description);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setDividerVisible(boolean visible) {
        this.item.setDividerVisible(visible);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setDownloaded(boolean downloaded) {
        this.item.setDownloaded(downloaded);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setDownloadedAudioTrait(int audioTrait) {
        this.item.setDownloadedAudioTrait(audioTrait);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setEditable(boolean editable) {
        this.item.setEditable(editable);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setFileSize(long fileSize) {
        this.item.setFileSize(fileSize);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setFollowing(boolean following) {
        this.item.setFollowing(following);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setFormerIds(String[] formerIds) {
        this.item.setFormerIds(formerIds);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setHasExtraBackgroundColor(boolean hasExtraBackgroundColor) {
        this.item.setHasExtraBackgroundColor(hasExtraBackgroundColor);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setHiddenOnSocialProfile(boolean isHidden) {
        this.item.setHiddenOnSocialProfile(isHidden);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setImageUrl(String imageUrl) {
        if (imageUrl != null) {
            this.item.setImageUrl(imageUrl);
            post(imageUrl);
        }
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setImageUrlCacheKey(String cacheKey) {
        this.item.setImageUrlCacheKey(cacheKey);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setImageUrls(String[] urls) {
        C19981l.m26525g(urls, "urls");
        this.item.setImageUrls(urls);
        post(urls);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setImpressionEnabled(boolean enabled) {
        this.item.setImpressionEnabled(enabled);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setInLibrary(boolean inLibrary) {
        this.item.setInLibrary(inLibrary);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setIsFromCollaborativeContainer(boolean isFromCollaborativeContainer) {
        this.item.setIsFromCollaborativeContainer(isFromCollaborativeContainer);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setIsMasteredForItunes(boolean isMasteredForItunes) {
        this.item.setIsMasteredForItunes(isMasteredForItunes);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setIsMediaKindVideo(boolean IsMediaKindVideo) {
        this.item.setIsMediaKindVideo(IsMediaKindVideo);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setIsSmartGenius(boolean isSmartGenius) {
        this.item.setIsSmartGenius(isSmartGenius);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setMovementName(String movementName) {
        this.item.setMovementName(movementName);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setMovementNumber(int number) {
        this.item.setMovementNumber(number);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setPieceId(String pieceId) {
        this.item.setPieceId(pieceId);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setPlaying(boolean isPlaying) {
        this.item.setPlaying(isPlaying);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setPlaylistItemPersistentId(long playlistItemPersistentId) {
        this.item.setPlaylistItemPersistentId(playlistItemPersistentId);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setPopularity(float popularity) {
        this.item.setPopularity(popularity);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setPosition(int position) {
        this.item.setPosition(position);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setPositionInPlaylist(int positionInPlaylist) {
        this.item.setPositionInPlaylist(positionInPlaylist);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setProgress(float progress) {
        this.item.setProgress(progress);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setReactionCount(long reactionCount) {
        this.item.setReactionCount(reactionCount);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setReason(String reason) {
        this.item.setReason(reason);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setRecommendationId(String recommendationId) {
        this.item.setRecommendationId(recommendationId);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setReportingAdamId(long reportingAdamId) {
        this.item.setReportingAdamId(reportingAdamId);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setSearchWeight(int searchWeight) {
        this.item.setSearchWeight(searchWeight);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setSectionName(String sectionName) {
        this.item.setSectionName(sectionName);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setSectionTitle(String sectionTitle) {
        this.item.setSectionTitle(sectionTitle);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setSharedPlaylist(boolean isPublic) {
        this.item.setSharedPlaylist(isPublic);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setShowWorkAsDisplayName(int showWorkAsDisplayName) {
        this.item.setShowWorkAsDisplayName(showWorkAsDisplayName);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setSocialProfileFollowStatus(SocialProfileStatus status) {
        this.item.setSocialProfileFollowStatus(status);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setSubTitle(String subTitle) {
        this.item.setSubTitle(subTitle);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setTitle(String title) {
        this.item.setTitle(title);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setUrl(String url) {
        this.item.setUrl(url);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setWorkArtist(String workArtist) {
        this.item.setWorkArtist(workArtist);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setWorkName(String workName) {
        this.item.setWorkName(workName);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.android.music.model.extensions.Delegator
    /* JADX INFO: renamed from: getDelegate, reason: from getter */
    public CollectionItemView getItem() {
        return this.item;
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getImageUrl(ArtworkVariantType variantType) {
        return this.item.getImageUrl(variantType);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public String getImageUrlCacheKey(ArtworkVariantType variantType) {
        return this.item.getImageUrlCacheKey(variantType);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setArtworkToken(String artworkToken) {
        this.item.setArtworkToken(artworkToken);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setImageUrlCacheKey(String cacheKey, ArtworkVariantType variantType) {
        this.item.setImageUrlCacheKey(cacheKey, variantType);
    }

    @Override // com.apple.android.music.model.CollectionItemView
    public void setImageUrl(String imageUrl, ArtworkVariantType variantType) {
        this.item.setImageUrl(imageUrl, variantType);
        post(imageUrl);
    }

    public /* synthetic */ DelegatingCollectionItemView(CollectionItemView collectionItemView, MutableLiveData mutableLiveData, boolean z10, int i10, C19976g c19976g) {
        this(collectionItemView, mutableLiveData, (i10 & 4) != 0 ? false : z10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DelegatingCollectionItemView(CollectionItemView item) {
        this(item, new MutableLiveData(), false, 4, null);
        C19981l.m26525g(item, "item");
    }

    private final void post(String[] imageUrls) {
        if (!this.liveImageUrls.hasObservers() && !this.alwaysPostImageUrls) {
            this.item.getTitle();
            C10075n.m14368b0(imageUrls, null, null, null, null, 63);
        } else {
            this.liveImageUrls.postValue(imageUrls);
        }
    }
}
